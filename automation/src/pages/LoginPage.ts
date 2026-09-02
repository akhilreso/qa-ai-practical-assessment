import { Page, Locator } from '@playwright/test';
import { BasePage } from '../base/BasePage';
import { LoginLocators } from '../locators';
import { HeaderComponent } from '../components/HeaderComponent';
import { CustomAssertions } from '../utils/custom-assertions';
import { ILoginPage } from '../interfaces';

export class LoginPage extends BasePage implements ILoginPage {
  readonly header: HeaderComponent;
  readonly form: Locator;
  readonly emailInput: Locator;
  readonly passwordInput: Locator;
  readonly submitButton: Locator;

  constructor(page: Page) {
    super(page);
    this.header = new HeaderComponent(page);
    this.form = page.locator(LoginLocators.form);
    this.emailInput = page.locator(LoginLocators.emailInput);
    this.passwordInput = page.locator(LoginLocators.passwordInput);
    this.submitButton = page.locator(LoginLocators.submitButton);
  }

  async openLoginPage(): Promise<void> {
    await this.navigate('/auth/login');
    await this.form.waitFor({ state: 'visible' });
  }

  async login(email: string, password: string): Promise<void> {
    await this.openLoginPage();
    await this.submitCredentials(email, password);
    await this.page.waitForURL('**/account**', { timeout: 15000 });
  }

  async submitCredentials(email: string, password: string): Promise<void> {
    if (!this.page.url().includes('/auth/login')) {
      await this.openLoginPage();
    }
    await this.fillInput(this.emailInput, email);
    await this.fillInput(this.passwordInput, password);
    await this.clickElement(this.submitButton);
  }

  async assertLoginFormVisible(): Promise<void> {
    await CustomAssertions.assertVisible(this.form);
    await CustomAssertions.assertVisible(this.emailInput);
    await CustomAssertions.assertVisible(this.passwordInput);
  }

  async assertLoginRejected(): Promise<void> {
    await this.page.waitForURL('**/auth/login');
    await CustomAssertions.assertVisible(this.form);
    await CustomAssertions.assertVisible(
      this.page.locator('[role="alert"], .alert-danger').filter({ hasText: /invalid|failed/i }).first(),
    );
  }
}
