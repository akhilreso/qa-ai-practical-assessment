import { Page, Locator } from '@playwright/test';
import { BasePage } from '../base/BasePage';
import { RegisterLocators } from '../locators';
import { CustomAssertions } from '../utils/custom-assertions';

export interface RegisterUserData {
  firstName: string;
  lastName: string;
  email: string;
  password: string;
  phone?: string;
  dob?: string;
}

export class RegisterPage extends BasePage {
  readonly firstNameInput: Locator;
  readonly lastNameInput: Locator;
  readonly emailInput: Locator;
  readonly passwordInput: Locator;
  readonly phoneInput: Locator;
  readonly dobInput: Locator;
  readonly streetInput: Locator;
  readonly houseNumberInput: Locator;
  readonly cityInput: Locator;
  readonly stateInput: Locator;
  readonly countrySelect: Locator;
  readonly postalCodeInput: Locator;
  readonly submitButton: Locator;

  constructor(page: Page) {
    super(page);
    this.firstNameInput = page.locator(RegisterLocators.firstNameInput);
    this.lastNameInput = page.locator(RegisterLocators.lastNameInput);
    this.emailInput = page.locator(RegisterLocators.emailInput);
    this.passwordInput = page.locator(RegisterLocators.passwordInput);
    this.phoneInput = page.locator(RegisterLocators.phoneInput);
    this.dobInput = page.locator(RegisterLocators.dobInput);
    this.streetInput = page.locator(RegisterLocators.streetInput);
    this.houseNumberInput = page.locator(RegisterLocators.houseNumberInput);
    this.cityInput = page.locator(RegisterLocators.cityInput);
    this.stateInput = page.locator(RegisterLocators.stateInput);
    this.countrySelect = page.locator(RegisterLocators.countrySelect);
    this.postalCodeInput = page.locator(RegisterLocators.postalCodeInput);
    this.submitButton = page.locator(RegisterLocators.submitButton);
  }

  async openRegisterPage(): Promise<void> {
    await this.navigate('/auth/register');
    await this.emailInput.waitFor({ state: 'visible', timeout: 15000 });
  }

  async register(user: RegisterUserData): Promise<void> {
    await this.openRegisterPage();
    await this.fillInput(this.firstNameInput, user.firstName);
    await this.fillInput(this.lastNameInput, user.lastName);
    await this.fillInput(this.emailInput, user.email);
    await this.fillInput(this.passwordInput, user.password);
    if (await this.phoneInput.isVisible()) {
      await this.fillInput(this.phoneInput, user.phone || '0987654321');
    }
    if (await this.dobInput.isVisible()) {
      await this.fillInput(this.dobInput, user.dob || '1990-01-01');
    }
    if (await this.countrySelect.isVisible()) {
      await this.countrySelect.selectOption('NL');
    }
    if (await this.postalCodeInput.isVisible()) {
      await this.fillInput(this.postalCodeInput, '1011AB');
    }
    if (await this.houseNumberInput.isVisible()) {
      await this.fillInput(this.houseNumberInput, '1');
    }
    if (await this.streetInput.isVisible()) {
      await this.fillInput(this.streetInput, 'Test Street');
    }
    if (await this.cityInput.isVisible()) {
      await this.fillInput(this.cityInput, 'Amsterdam');
    }
    if (await this.stateInput.isVisible()) {
      await this.fillInput(this.stateInput, 'Noord-Holland');
    }
    await this.clickElement(this.submitButton);
    await this.page.waitForURL('**/auth/login**', { timeout: 15000 });
  }

  async assertRegisterFormVisible(): Promise<void> {
    await CustomAssertions.assertVisible(this.emailInput);
    await CustomAssertions.assertVisible(this.passwordInput);
  }
}
