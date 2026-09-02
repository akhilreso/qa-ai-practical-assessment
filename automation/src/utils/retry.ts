import { Page } from '@playwright/test';
import config from '../config/environment';
import { Logger } from './logger';

export async function retryAction<T>(
  action: () => Promise<T>,
  options: { retries?: number; delayMs?: number; label?: string } = {},
): Promise<T> {
  const retries = options.retries ?? config.retry.count;
  const delayMs = options.delayMs ?? config.retry.delayMs;
  const label = options.label ?? 'action';
  const logger = Logger.getInstance();
  let lastError: Error | undefined;

  for (let attempt = 1; attempt <= retries + 1; attempt++) {
    try {
      return await action();
    } catch (error) {
      lastError = error as Error;
      logger.warn(`Retry ${attempt}/${retries + 1} failed for ${label}`, {
        error: lastError.message,
      });
      if (attempt <= retries) {
        await new Promise((resolve) => setTimeout(resolve, delayMs));
      }
    }
  }

  throw lastError;
}

export async function waitForNetworkIdle(page: Page, timeout = 5000): Promise<void> {
  await page.waitForLoadState('networkidle', { timeout }).catch(() => {
    /* optional */
  });
}

export function generateUniqueEmail(prefix = 'qa'): string {
  return `${prefix}.${Date.now()}.${Math.random().toString(36).slice(2, 8)}@automation.test`;
}

export function generateUniqueUsername(prefix = 'user'): string {
  return `${prefix}_${Date.now()}_${Math.random().toString(36).slice(2, 6)}`;
}

export function generateUUID(): string {
  return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, (c) => {
    const r = (Math.random() * 16) | 0;
    const v = c === 'x' ? r : (r & 0x3) | 0x8;
    return v.toString(16);
  });
}

export function getTimestamp(): string {
  return new Date().toISOString();
}
