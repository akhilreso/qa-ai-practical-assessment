import { Page, Locator } from '@playwright/test';
import { ProductLocators } from '../locators';
import { CustomAssertions } from '../utils/custom-assertions';

export class ProductCard {
  readonly page: Page;
  readonly card: Locator;

  constructor(page: Page, index = 0) {
    this.page = page;
    this.card = page.locator(ProductLocators.productCards).nth(index);
  }

  async getTitle(): Promise<string> {
    return (await this.card.locator(ProductLocators.productTitle).textContent()) ?? '';
  }

  async getPrice(): Promise<string> {
    return (await this.card.locator(ProductLocators.productPrice).textContent()) ?? '';
  }

  async clickProduct(): Promise<void> {
    await this.card.locator(ProductLocators.productTitle).click();
  }

  async assertCardVisible(): Promise<void> {
    await CustomAssertions.assertVisible(this.card);
  }
}
