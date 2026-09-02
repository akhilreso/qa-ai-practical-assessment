import { Page } from '@playwright/test';
import { BasePage } from '../base/BasePage';
import { InvoiceLocators } from '../locators';

export class InvoicePage extends BasePage {
  async assertInvoiceGenerated(): Promise<void> {
    await this.page.getByText(/Thanks for your order/i).waitFor({ state: 'visible', timeout: 20000 });
  }

  async openInvoicesList(): Promise<void> {
    await this.navigate('/account/invoices');
    await this.page.waitForLoadState('domcontentloaded');
  }

  async assertInvoicesPageLoaded(): Promise<void> {
    await this.page.locator('table, [data-test*="invoice"], .invoice').first().waitFor({
      state: 'visible',
      timeout: 15000,
    });
  }

  async getOrderId(): Promise<string> {
    const invoiceEl = this.page.locator(InvoiceLocators.invoiceNumber).first();
    if (await invoiceEl.isVisible()) {
      return (await invoiceEl.textContent())?.trim() ?? '';
    }
    const body = await this.page.locator('body').innerText();
    const match = body.match(/INV[-\w]+/i);
    return match?.[0] ?? '';
  }
}
