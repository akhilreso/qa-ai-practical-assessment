import { APIRequestContext, APIResponse } from '@playwright/test';
import { IApiClient } from '../../interfaces';
import { Logger } from '../../utils/logger';

export class BaseApiClient implements IApiClient {
  protected request: APIRequestContext;
  protected baseUrl: string;
  protected logger = Logger.getInstance();

  constructor(request: APIRequestContext, baseUrl: string) {
    this.request = request;
    this.baseUrl = baseUrl;
  }

  protected buildUrl(endpoint: string): string {
    return endpoint.startsWith('http') ? endpoint : `${this.baseUrl}${endpoint}`;
  }

  protected async handleResponse<T>(response: APIResponse): Promise<T> {
    const body = await response.text();
    this.logger.info('API Response', {
      status: response.status(),
      url: response.url(),
    });
    if (!response.ok()) {
      throw new Error(`API Error ${response.status()}: ${body}`);
    }
    return body ? (JSON.parse(body) as T) : ({} as T);
  }

  async get<T>(endpoint: string, headers: Record<string, string> = {}): Promise<T> {
    const response = await this.request.get(this.buildUrl(endpoint), { headers });
    return this.handleResponse<T>(response);
  }

  async post<T>(
    endpoint: string,
    body?: unknown,
    headers: Record<string, string> = {},
  ): Promise<T> {
    const response = await this.request.post(this.buildUrl(endpoint), {
      data: body,
      headers,
    });
    return this.handleResponse<T>(response);
  }

  async put<T>(
    endpoint: string,
    body?: unknown,
    headers: Record<string, string> = {},
  ): Promise<T> {
    const response = await this.request.put(this.buildUrl(endpoint), {
      data: body,
      headers,
    });
    return this.handleResponse<T>(response);
  }

  async delete<T>(endpoint: string, headers: Record<string, string> = {}): Promise<T> {
    const response = await this.request.delete(this.buildUrl(endpoint), { headers });
    return this.handleResponse<T>(response);
  }

  async getRaw(endpoint: string, headers: Record<string, string> = {}): Promise<APIResponse> {
    return this.request.get(this.buildUrl(endpoint), { headers });
  }

  async postRaw(
    endpoint: string,
    body?: unknown,
    headers: Record<string, string> = {},
  ): Promise<APIResponse> {
    return this.request.post(this.buildUrl(endpoint), { data: body, headers });
  }
}
