import { Page, Locator } from '@playwright/test';

export interface IBasePage {
  readonly page: Page;
  navigate(path?: string): Promise<void>;
  waitForPageLoad(): Promise<void>;
  takeScreenshot(name: string): Promise<void>;
  getTitle(): Promise<string>;
  getUrl(): string;
}

export interface ILoginPage extends IBasePage {
  login(email: string, password: string): Promise<void>;
}

export interface IRegisterPage extends IBasePage {
  register(email: string, password: string): Promise<void>;
}

export interface IProductPage extends IBasePage {
  selectProductByIndex(index: number): Promise<void>;
  addToCart(): Promise<void>;
}

export interface ICartPage extends IBasePage {
  openCart(): Promise<void>;
  getCartItems(): Locator;
  proceedToCheckout(): Promise<void>;
}

export interface ICheckoutPage extends IBasePage {
  completeCodCheckout(address: import('../types').Address): Promise<void>;
}

export interface IApiClient {
  get<T>(endpoint: string, headers?: Record<string, string>): Promise<T>;
  post<T>(endpoint: string, body?: unknown, headers?: Record<string, string>): Promise<T>;
  put<T>(endpoint: string, body?: unknown, headers?: Record<string, string>): Promise<T>;
  delete<T>(endpoint: string, headers?: Record<string, string>): Promise<T>;
}

export interface ILogger {
  info(message: string, meta?: Record<string, unknown>): void;
  warn(message: string, meta?: Record<string, unknown>): void;
  error(message: string, meta?: Record<string, unknown>): void;
  debug(message: string, meta?: Record<string, unknown>): void;
}
