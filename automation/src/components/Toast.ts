import { Page, Locator } from '@playwright/test';
import { CommonLocators } from '../locators';
import { CustomAssertions } from '../utils/custom-assertions';

export class Toast {
  readonly page: Page;
  readonly toast: Locator;

  constructor(page: Page) {
    this.page = page;
    this.toast = page.locator(CommonLocators.toast).first();
  }

  async waitForToast(): Promise<void> {
    await this.toast.waitFor({ state: 'visible', timeout: 10000 }).catch(() => undefined);
  }

  async getMessage(): Promise<string> {
    return (await this.toast.textContent()) ?? '';
  }

  async assertToastContains(text: string): Promise<void> {
    await this.waitForToast();
    await CustomAssertions.assertContainsText(this.toast, text);
  }
}
