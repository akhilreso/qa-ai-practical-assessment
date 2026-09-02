import { expect, Locator, Page } from '@playwright/test';

export class CustomAssertions {
  static async assertVisible(locator: Locator, message?: string): Promise<void> {
    await expect(locator, message).toBeVisible();
  }

  static async assertHidden(locator: Locator, message?: string): Promise<void> {
    await expect(locator, message).toBeHidden();
  }

  static async assertText(locator: Locator, expected: string | RegExp, message?: string): Promise<void> {
    await expect(locator, message).toHaveText(expected);
  }

  static async assertContainsText(locator: Locator, text: string, message?: string): Promise<void> {
    await expect(locator, message).toContainText(text);
  }

  static async assertUrl(page: Page, url: string | RegExp, message?: string): Promise<void> {
    await expect(page, message).toHaveURL(url);
  }

  static async assertTitle(page: Page, title: string | RegExp, message?: string): Promise<void> {
    await expect(page, message).toHaveTitle(title);
  }

  static async assertCount(locator: Locator, count: number, message?: string): Promise<void> {
    await expect(locator, message).toHaveCount(count);
  }

  static async assertEnabled(locator: Locator, message?: string): Promise<void> {
    await expect(locator, message).toBeEnabled();
  }

  static async assertDisabled(locator: Locator, message?: string): Promise<void> {
    await expect(locator, message).toBeDisabled();
  }

  static async softAssertVisible(locator: Locator): Promise<void> {
    await expect.soft(locator).toBeVisible();
  }

  static async softAssertText(locator: Locator, expected: string): Promise<void> {
    await expect.soft(locator).toHaveText(expected);
  }
}
