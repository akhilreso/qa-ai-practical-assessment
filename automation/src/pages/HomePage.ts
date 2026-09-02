import { Page, Locator } from '@playwright/test';
import { BasePage } from '../base/BasePage';
import { HeaderLocators, ProductLocators } from '../locators';
import { HeaderComponent } from '../components/HeaderComponent';
import { SearchComponent } from '../components/SearchComponent';
import { FooterComponent } from '../components/FooterComponent';
import { CustomAssertions } from '../utils/custom-assertions';
import { retryAction } from '../utils/retry';

export class HomePage extends BasePage {
  readonly header: HeaderComponent;
  readonly search: SearchComponent;
  readonly footer: FooterComponent;
  readonly productCards: Locator;

  constructor(page: Page) {
    super(page);
    this.header = new HeaderComponent(page);
    this.search = new SearchComponent(page);
    this.footer = new FooterComponent(page);
    this.productCards = page.locator('a[href*="/product/"]');
  }

  async navigateToHome(): Promise<void> {
    await retryAction(
      async () => {
        await this.navigate('/');
        await this.productCards.first().waitFor({ state: 'visible', timeout: 30000 });
      },
      { retries: 2, delayMs: 2000, label: 'load product catalog' },
    );
  }

  async getProductCount(): Promise<number> {
    return this.productCards.count();
  }

  async assertProductsDisplayed(): Promise<void> {
    const count = await this.getProductCount();
    await CustomAssertions.assertVisible(this.productCards.first());
    if (count === 0) throw new Error('No products displayed on home page');
  }

  async filterByCategory(categoryName: string): Promise<void> {
    await this.page.locator(`[data-test^="category-"]`).first().waitFor({ state: 'visible' });
    await this.page.getByLabel(categoryName, { exact: false }).check().catch(async () => {
      await this.page.locator(`text=${categoryName}`).first().click();
    });
    await this.productCards.first().waitFor({ state: 'visible', timeout: 10000 });
  }

  async openProductByIndex(index: number): Promise<void> {
    await this.productCards.nth(index).click();
    await this.page.locator(ProductLocators.productName).waitFor({ state: 'visible', timeout: 10000 });
  }
}
