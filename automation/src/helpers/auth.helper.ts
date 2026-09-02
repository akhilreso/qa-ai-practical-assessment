import { Page } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';
import { RegisterPage } from '../pages/RegisterPage';
import config from '../config/environment';
import { generateUniqueEmail } from '../utils/retry';

export class AuthHelper {
  static async loginWithDefaultUser(page: Page): Promise<void> {
    const loginPage = new LoginPage(page);
    await loginPage.login(config.credentials.email, config.credentials.password);
  }

  static async registerAndLogin(page: Page): Promise<{ email: string; password: string }> {
    const email = generateUniqueEmail('auto');
    const password = `Aa1!${Date.now()}${Math.random().toString(36).slice(2, 10)}`;
    const registerPage = new RegisterPage(page);
    const loginPage = new LoginPage(page);

    await registerPage.register({
      firstName: 'Auto',
      lastName: 'Tester',
      email,
      password,
    });
    await loginPage.login(email, password);
    await page.waitForURL('**/account**', { timeout: 15000 });
    return { email, password };
  }
}
