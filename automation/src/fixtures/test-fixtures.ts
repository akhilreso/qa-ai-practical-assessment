import { test as base } from '@playwright/test';
import { PageFactory } from '../base/PageFactory';
import { LoginPage } from '../pages/LoginPage';
import { RegisterPage } from '../pages/RegisterPage';
import { HomePage } from '../pages/HomePage';
import { ProductPage } from '../pages/ProductPage';
import { CartPage } from '../pages/CartPage';
import { CheckoutPage } from '../pages/CheckoutPage';
import { InvoicePage } from '../pages/InvoicePage';
import config from '../config/environment';

type TestFixtures = {
  pages: PageFactory;
  loginPage: LoginPage;
  registerPage: RegisterPage;
  homePage: HomePage;
  productPage: ProductPage;
  cartPage: CartPage;
  checkoutPage: CheckoutPage;
  invoicePage: InvoicePage;
  testUser: { email: string; password: string };
  billingAddress: {
    street: string;
    house_number: string;
    city: string;
    state: string;
    country: string;
    postal_code: string;
  };
};

export const test = base.extend<TestFixtures>({
  pages: async ({ page }, use) => {
    await use(new PageFactory(page));
  },
  loginPage: async ({ page }, use) => {
    await use(new LoginPage(page));
  },
  registerPage: async ({ page }, use) => {
    await use(new RegisterPage(page));
  },
  homePage: async ({ page }, use) => {
    const homePage = new HomePage(page);
    await homePage.navigateToHome();
    await use(homePage);
  },
  productPage: async ({ page }, use) => {
    await use(new ProductPage(page));
  },
  cartPage: async ({ page }, use) => {
    await use(new CartPage(page));
  },
  checkoutPage: async ({ page }, use) => {
    await use(new CheckoutPage(page));
  },
  invoicePage: async ({ page }, use) => {
    await use(new InvoicePage(page));
  },
  testUser: async ({}, use) => {
    await use({
      email: config.credentials.email,
      password: config.credentials.password,
    });
  },
  billingAddress: async ({}, use) => {
    await use({
      street: 'Autarboulevard',
      house_number: '1',
      city: 'Amsterdam',
      state: 'Noord-Holland',
      country: 'NL',
      postal_code: '1011AB',
    });
  },
});

export { expect } from '@playwright/test';
