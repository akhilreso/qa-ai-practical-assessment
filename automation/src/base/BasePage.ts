import { Page, Locator } from '@playwright/test';
import { IBasePage } from '../interfaces';
import { Logger } from '../utils/logger';
import { retryAction } from '../utils/retry';

export abstract class BasePage implements IBasePage {
  readonly page: Page;
  protected logger = Logger.getInstance();

  constructor(page: Page) {
    this.page = page;
  }

  async navigate(path = '/'): Promise<void> {
    await retryAction(
      async () => {
        await this.page.goto(path, { waitUntil: 'domcontentloaded' });
      },
      { label: `navigate to ${path}` },
    );
  }

  async waitForPageLoad(): Promise<void> {
    await this.page.waitForLoadState('domcontentloaded');
  }

  async waitForNetworkIdle(timeout = 5000): Promise<void> {
    await this.page.waitForLoadState('networkidle', { timeout }).catch(() => undefined);
  }

  async takeScreenshot(name: string): Promise<void> {
    const screenshotPath = `../screenshots/${name}-${Date.now()}.png`;
    await this.page.screenshot({ path: screenshotPath, fullPage: true });
    this.logger.info('Screenshot captured', { path: screenshotPath });
  }

  async getTitle(): Promise<string> {
    return this.page.title();
  }

  getUrl(): string {
    return this.page.url();
  }

  protected async clickElement(locator: Locator): Promise<void> {
    await locator.waitFor({ state: 'visible' });
    await locator.click();
  }

  protected async fillInput(locator: Locator, value: string): Promise<void> {
    await locator.waitFor({ state: 'visible' });
    await locator.clear();
    await locator.fill(value);
  }

  protected async getText(locator: Locator): Promise<string> {
    await locator.waitFor({ state: 'visible' });
    return (await locator.textContent()) ?? '';
  }

  protected async isVisible(locator: Locator): Promise<boolean> {
    return locator.isVisible();
  }
}
