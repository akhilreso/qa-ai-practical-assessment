import { Page, Locator, expect } from '@playwright/test';
import { HeaderLocators } from '../locators';
import { CustomAssertions } from '../utils/custom-assertions';

export class HeaderComponent {
  readonly page: Page;
  readonly signInLink: Locator;
  readonly signOutLink: Locator;
  readonly cartLink: Locator;
  readonly myAccountLink: Locator;
  readonly myInvoicesLink: Locator;
  readonly userMenuButton: Locator;

  constructor(page: Page) {
    this.page = page;
    this.signInLink = page.locator(HeaderLocators.signInLink);
    this.signOutLink = page.locator(HeaderLocators.signOutLink);
    this.cartLink = page.locator(HeaderLocators.cartLink);
    this.myAccountLink = page.locator(HeaderLocators.myAccountLink);
    this.myInvoicesLink = page.locator(HeaderLocators.myInvoicesLink);
    this.userMenuButton = page.locator('[data-test="nav-my-account"], nav button.dropdown-toggle').first();
  }

  async clickSignIn(): Promise<void> {
    await this.signInLink.click();
  }

  async openUserMenu(): Promise<void> {
    const menuButton = this.page.locator('nav button').filter({ hasText: /Tester|Account|@/ }).first();
    if (await menuButton.isVisible()) {
      await menuButton.click();
    }
  }

  async clickLogout(): Promise<void> {
    await this.openUserMenu();
    await this.signOutLink.click({ force: true });
    await this.signInLink.waitFor({ state: 'visible', timeout: 10000 });
  }

  async clickCart(): Promise<void> {
    await this.cartLink.click();
  }

  async assertUserLoggedIn(displayName?: string): Promise<void> {
    await expect(this.signInLink).toBeHidden({ timeout: 15000 });
    if (displayName) {
      await this.page
        .locator('nav')
        .getByText(displayName, { exact: false })
        .first()
        .waitFor({ state: 'visible', timeout: 10000 });
    }
  }

  async assertUserLoggedOut(): Promise<void> {
    await CustomAssertions.assertVisible(this.signInLink);
  }
}
