import { Page, Locator } from '@playwright/test';
import { BasePage } from '../base/BasePage';
import { ProductLocators } from '../locators';
import { CustomAssertions } from '../utils/custom-assertions';
import { IProductPage } from '../interfaces';

export class ProductPage extends BasePage implements IProductPage {
  readonly productName: Locator;
  readonly productPrice: Locator;
  readonly productDescription: Locator;
  readonly addToCartButton: Locator;
  readonly quantityInput: Locator;

  constructor(page: Page) {
    super(page);
    this.productName = page.locator(ProductLocators.productName);
    this.productPrice = page.locator(ProductLocators.productPrice);
    this.productDescription = page.locator(ProductLocators.productDescription);
    this.addToCartButton = page.locator(ProductLocators.addToCartButton);
    this.quantityInput = page.locator(ProductLocators.quantityInput);
  }

  async selectProductByIndex(index: number): Promise<void> {
    await this.page.locator('a[href*="/product/"]').nth(index).click();
    await this.productName.waitFor({ state: 'visible', timeout: 10000 });
  }

  async addToCart(): Promise<void> {
    await this.clickElement(this.addToCartButton);
    await this.page.locator('[data-test="nav-cart"], [data-test="cart-quantity"]').first().waitFor({
      state: 'visible',
      timeout: 10000,
    });
  }

  async assertProductDetailsVisible(): Promise<void> {
    await CustomAssertions.assertVisible(this.productName);
    await CustomAssertions.assertVisible(this.productPrice);
    await CustomAssertions.assertVisible(this.addToCartButton);
  }

  async getProductName(): Promise<string> {
    return this.getText(this.productName);
  }
}
