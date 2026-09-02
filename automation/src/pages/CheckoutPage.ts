import { Page, Locator, expect } from '@playwright/test';
import { BasePage } from '../base/BasePage';
import { CartLocators, CheckoutLocators } from '../locators';
import { CustomAssertions } from '../utils/custom-assertions';
import { Address } from '../types';

export class CheckoutPage extends BasePage {
  readonly proceedStep2: Locator;
  readonly proceedStep3: Locator;
  readonly countrySelect: Locator;
  readonly postalCodeInput: Locator;
  readonly houseNumberInput: Locator;
  readonly streetInput: Locator;
  readonly cityInput: Locator;
  readonly stateInput: Locator;
  readonly paymentMethodSelect: Locator;
  readonly finishButton: Locator;
  readonly confirmButton: Locator;
  readonly paymentSuccessMessage: Locator;

  constructor(page: Page) {
    super(page);
    this.proceedStep2 = page.locator(CartLocators.proceedStep2);
    this.proceedStep3 = page.locator(CartLocators.proceedStep3);
    this.countrySelect = page.locator(CheckoutLocators.countrySelect);
    this.postalCodeInput = page.locator(CheckoutLocators.postalCodeInput);
    this.houseNumberInput = page.locator(CheckoutLocators.houseNumberInput);
    this.streetInput = page.locator(CheckoutLocators.streetInput);
    this.cityInput = page.locator(CheckoutLocators.cityInput);
    this.stateInput = page.locator(CheckoutLocators.stateInput);
    this.paymentMethodSelect = page.locator(CheckoutLocators.paymentMethodSelect);
    this.finishButton = page.locator(CheckoutLocators.finishButton);
    this.confirmButton = page.locator(CheckoutLocators.confirmButton);
    this.paymentSuccessMessage = page.locator(CheckoutLocators.paymentSuccessMessage);
  }

  async proceedToBilling(): Promise<void> {
    await this.clickElement(this.proceedStep2);
  }

  async fillBillingAddress(address: Address): Promise<void> {
    await this.countrySelect.selectOption(address.country).catch(async () => {
      await this.countrySelect.selectOption({ label: 'Netherlands (the)' });
    });
    await this.postalCodeInput.fill(address.postal_code);
    await this.houseNumberInput.fill(address.house_number);
    await this.houseNumberInput.press('Tab');
    await this.page.waitForTimeout(1000);

    if (await this.streetInput.isVisible()) {
      await this.streetInput.fill(address.street);
    }
    if (await this.cityInput.isVisible()) {
      await this.cityInput.fill(address.city);
    }
    if (await this.stateInput.isVisible()) {
      await this.stateInput.fill(address.state);
    }

    for (let attempt = 0; attempt < 3; attempt++) {
      await this.page.waitForTimeout(1500);
      if (await this.proceedStep3.isEnabled()) break;
      await this.houseNumberInput.fill(address.house_number);
      await this.houseNumberInput.press('Tab');
    }

    await expect(this.postalCodeInput).toHaveValue(address.postal_code);
    await expect(this.houseNumberInput).toHaveValue(address.house_number);
    await expect(this.proceedStep3).toBeEnabled({ timeout: 30000 });
  }

  async proceedToPayment(): Promise<void> {
    await expect(this.proceedStep3).toBeEnabled({ timeout: 30000 });
    await this.clickElement(this.proceedStep3);
  }

  async selectCashOnDelivery(): Promise<void> {
    await this.paymentMethodSelect.selectOption('cash-on-delivery', { force: true });
  }

  async validatePayment(): Promise<void> {
    await this.clickElement(this.finishButton);
    await this.paymentSuccessMessage.waitFor({ state: 'visible', timeout: 15000 });
  }

  async confirmInvoice(): Promise<void> {
    const confirm = this.page.getByRole('button', { name: 'Confirm' });
    const orderConfirmation = this.page.getByText(/Thanks for your order/i);
    await expect(confirm).toBeVisible({ timeout: 15000 });
    await confirm.click();

    const completed = await orderConfirmation
      .waitFor({ state: 'visible', timeout: 20000 })
      .then(() => true)
      .catch(() => false);

    if (!completed && (await confirm.isVisible().catch(() => false))) {
      await confirm.click();
      await orderConfirmation.waitFor({ state: 'visible', timeout: 20000 });
    }
  }

  async completeCodCheckout(address: Address): Promise<void> {
    await this.proceedToBilling();
    await this.fillBillingAddress(address);
    await this.proceedToPayment();
    await this.selectCashOnDelivery();
    await this.validatePayment();
    await this.confirmInvoice();
  }

  async assertPaymentValidated(): Promise<void> {
    await CustomAssertions.assertVisible(this.paymentSuccessMessage);
  }
}
