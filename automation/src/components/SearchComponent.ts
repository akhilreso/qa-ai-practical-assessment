import { Page, Locator } from '@playwright/test';
import { ProductLocators, SearchLocators } from '../locators';

export class SearchComponent {
  readonly page: Page;
  readonly searchInput: Locator;
  readonly categoryLinks: Locator;

  constructor(page: Page) {
    this.page = page;
    this.searchInput = page.locator(SearchLocators.searchInput);
    this.categoryLinks = page.locator(SearchLocators.categoryLinks);
  }

  async filterByCategory(category: string): Promise<void> {
    await this.page.locator(SearchLocators.categoryLinks).filter({ hasText: category }).click();
    await this.page.locator(ProductLocators.productCards).first().waitFor({ state: 'visible', timeout: 10000 });
  }

  async getCategoryCount(): Promise<number> {
    return this.categoryLinks.count();
  }

  async assertCategoryVisible(category: string): Promise<void> {
    await this.page.locator(SearchLocators.categoryLinks).filter({ hasText: category }).waitFor();
  }
}
