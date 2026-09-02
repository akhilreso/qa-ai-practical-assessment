import { Page, Locator } from '@playwright/test';
import { CommonLocators } from '../locators';

export class CommonModal {
  readonly page: Page;
  readonly modal: Locator;

  constructor(page: Page) {
    this.page = page;
    this.modal = page.locator(CommonLocators.modal).first();
  }

  async waitForModal(): Promise<void> {
    await this.modal.waitFor({ state: 'visible' });
  }

  async closeModal(): Promise<void> {
    const closeBtn = this.modal.locator('.close, [aria-label="Close"]');
    if (await closeBtn.isVisible()) {
      await closeBtn.click();
    }
  }

  async isVisible(): Promise<boolean> {
    return this.modal.isVisible();
  }
}
