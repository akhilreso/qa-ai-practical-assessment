import Ajv, { ErrorObject, ValidateFunction } from 'ajv';
import addFormats from 'ajv-formats';
import fs from 'fs';
import path from 'path';
import { expect } from '@playwright/test';

export type SchemaName =
  | 'auth-token'
  | 'user'
  | 'product'
  | 'cart'
  | 'cart-item'
  | 'categories';

export class SchemaValidator {
  private static instance: SchemaValidator;
  private readonly ajv: Ajv;
  private readonly validators: Map<SchemaName, ValidateFunction> = new Map();
  private readonly schemasDir: string;

  private constructor() {
    this.schemasDir = path.resolve(__dirname, '../schemas');
    this.ajv = new Ajv({ allErrors: true, strict: false });
    addFormats(this.ajv);
    this.loadSchemas();
  }

  static getInstance(): SchemaValidator {
    if (!SchemaValidator.instance) {
      SchemaValidator.instance = new SchemaValidator();
    }
    return SchemaValidator.instance;
  }

  private loadSchemas(): void {
    const loadOrder: SchemaName[] = ['cart-item', 'auth-token', 'user', 'product', 'cart', 'categories'];

    for (const name of loadOrder) {
      const filePath = path.join(this.schemasDir, `${name}.schema.json`);
      const schema = JSON.parse(fs.readFileSync(filePath, 'utf-8'));
      this.ajv.addSchema(schema);
      this.validators.set(name, this.ajv.compile(schema));
    }
  }

  validate(data: unknown, schemaName: SchemaName): { valid: boolean; errors: ErrorObject[] } {
    const validator = this.validators.get(schemaName);
    if (!validator) {
      throw new Error(`Schema not found: ${schemaName}`);
    }

    const valid = validator(data);
    return {
      valid: valid === true,
      errors: validator.errors ?? [],
    };
  }

  assertValid(data: unknown, schemaName: SchemaName, context?: string): void {
    const { valid, errors } = this.validate(data, schemaName);
    const label = context ? `${schemaName} (${context})` : schemaName;

    if (!valid) {
      const errorMessages = errors
        .map((e) => `${e.instancePath || '/'} ${e.message}`)
        .join('; ');
      expect(valid, `Schema validation failed for ${label}: ${errorMessages}`).toBe(true);
    }

    expect(valid, `Response should match ${label} schema`).toBe(true);
  }

  assertArrayItemsValid(data: unknown[], itemSchema: SchemaName, context?: string): void {
    expect(Array.isArray(data), `${context ?? itemSchema}: expected array`).toBe(true);
    data.forEach((item, index) => {
      this.assertValid(item, itemSchema, context ? `${context}[${index}]` : `[${index}]`);
    });
  }
}
