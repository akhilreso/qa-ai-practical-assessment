import { Page, Locator } from '@playwright/test';
import { BasePage } from '../base/BasePage';
import { CartLocators } from '../locators';
import { HeaderComponent } from '../components/HeaderComponent';
import { CustomAssertions } from '../utils/custom-assertions';
import { ICartPage } from '../interfaces';

export class CartPage extends BasePage implements ICartPage {
  readonly header: HeaderComponent;
  readonly productTitles: Locator;
  readonly cartTotal: Locator;
  readonly proceedStep1: Locator;

  constructor(page: Page) {
    super(page);
    this.header = new HeaderComponent(page);
    this.productTitles = page.locator(CartLocators.productTitle);
    this.cartTotal = page.locator(CartLocators.cartTotal);
    this.proceedStep1 = page.locator(CartLocators.proceedStep1);
  }

  async openCart(): Promise<void> {
    await this.navigate('/checkout');
    await this.proceedStep1.waitFor({ state: 'visible', timeout: 10000 });
  }

  getCartItems(): Locator {
    return this.productTitles;
  }

  async getCartItemCount(): Promise<number> {
    return this.productTitles.count();
  }

  async proceedToCheckout(): Promise<void> {
    await this.clickElement(this.proceedStep1);
  }

  async assertCartNotEmpty(): Promise<void> {
    await this.page.waitForFunction(
      () => document.querySelectorAll('[data-test="product-title"]').length > 0,
      { timeout: 15000 },
    );
    await CustomAssertions.assertVisible(this.productTitles.first());
  }

  async assertCartEmpty(): Promise<void> {
    await CustomAssertions.assertCount(this.productTitles, 0);
  }
}
