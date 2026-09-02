import { APIRequestContext } from '@playwright/test';
import { BaseApiClient } from './BaseApiClient';
import { AuthToken } from '../../types';
import { generateUniqueEmail } from '../../utils/retry';
import config from '../../config/environment';

export interface RegisterUserPayload {
  first_name: string;
  last_name: string;
  email: string;
  password: string;
  dob: string;
  phone: string;
  address: {
    street: string;
    city: string;
    state: string;
    country: string;
    postal_code: string;
  };
}

export class AuthApiClient extends BaseApiClient {
  private token: string | null = null;

  constructor(request: APIRequestContext, baseUrl: string) {
    super(request, baseUrl);
  }

  async register(user: RegisterUserPayload): Promise<Record<string, unknown>> {
    return this.post<Record<string, unknown>>('/users/register', user);
  }

  async registerAndLogin(user?: Partial<RegisterUserPayload>): Promise<{
    email: string;
    password: string;
    token: AuthToken;
  }> {
    let lastError: Error | undefined;

    for (let attempt = 1; attempt <= 3; attempt++) {
      const email = user?.email ?? generateUniqueEmail(`api${attempt}`);
      const password =
        user?.password ?? `Aa1!${Date.now()}${Math.random().toString(36).slice(2, 10)}`;
      const payload: RegisterUserPayload = {
        first_name: user?.first_name ?? 'Auto',
        last_name: user?.last_name ?? 'Tester',
        email,
        password,
        dob: user?.dob ?? '1990-01-01',
        phone: user?.phone ?? '5551234567',
        address: user?.address ?? {
          street: 'Autarboulevard',
          city: 'Amsterdam',
          state: 'Noord-Holland',
          country: 'Netherlands',
          postal_code: '1011AB',
        },
      };

      try {
        await this.register(payload);
        const token = await this.login(email, password);
        return { email, password, token };
      } catch (error) {
        lastError = error as Error;
        if (user?.email || attempt === 3) throw lastError;
        await new Promise((resolve) => setTimeout(resolve, attempt * 1000));
      }
    }

    throw lastError ?? new Error('Registration failed');
  }

  async login(email: string, password: string): Promise<AuthToken> {
    const response = await this.postRaw('/users/login', { email, password });
    const body = (await response.json()) as AuthToken & { error?: string };
    if (!response.ok() || !body.access_token) {
      throw new Error(
        `Login failed (${response.status()}): ${body.error ?? JSON.stringify(body)}`,
      );
    }
    this.token = body.access_token;
    return body;
  }

  async logout(): Promise<void> {
    if (!this.token) return;
    await this.get('/users/logout', this.getAuthHeaders());
    this.token = null;
  }

  async getCurrentUser<T = Record<string, unknown>>(): Promise<T> {
    return this.get<T>('/users/me', this.getAuthHeaders());
  }

  getToken(): string | null {
    return this.token;
  }

  getAuthHeaders(): Record<string, string> {
    if (!this.token) return {};
    return { Authorization: `Bearer ${this.token}` };
  }

  setToken(token: string): void {
    this.token = token;
  }

  clearToken(): void {
    this.token = null;
  }
}
