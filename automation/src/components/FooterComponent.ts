import { Page, Locator } from '@playwright/test';
import { FooterLocators } from '../locators';
import { CustomAssertions } from '../utils/custom-assertions';

export class FooterComponent {
  readonly page: Page;
  readonly footer: Locator;

  constructor(page: Page) {
    this.page = page;
    this.footer = page.locator(FooterLocators.footer);
  }

  async assertFooterVisible(): Promise<void> {
    await CustomAssertions.assertVisible(this.footer);
  }

  async scrollToFooter(): Promise<void> {
    await this.footer.scrollIntoViewIfNeeded();
  }
}
