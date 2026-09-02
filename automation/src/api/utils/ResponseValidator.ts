import { APIResponse, expect } from '@playwright/test';
import { SchemaValidator } from './SchemaValidator';

export class ResponseValidator {
  static async assertStatus(response: APIResponse, expectedStatus: number): Promise<void> {
    expect(response.status()).toBe(expectedStatus);
  }

  static async assertOk(response: APIResponse): Promise<void> {
    expect(response.ok()).toBeTruthy();
  }

  static async assertJsonBody<T>(response: APIResponse): Promise<T> {
    expect(response.headers()['content-type']).toContain('application/json');
    return response.json() as Promise<T>;
  }

  static async assertBodyContains(response: APIResponse, key: string): Promise<void> {
    const body = await response.json();
    expect(body).toHaveProperty(key);
  }

  static async assertArrayNotEmpty<T>(data: T[]): Promise<void> {
    expect(Array.isArray(data)).toBeTruthy();
    expect(data.length).toBeGreaterThan(0);
  }

  static assertProductSchema(product: Record<string, unknown>): void {
    SchemaValidator.getInstance().assertValid(product, 'product');
  }
}
