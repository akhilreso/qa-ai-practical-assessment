import { test, expect } from '../../fixtures/test-fixtures';
import { AuthHelper } from '../../helpers/auth.helper';

test.describe.configure({ mode: 'serial', timeout: 120000 });

test.describe('Toolshop End-to-End Flows @e2e', () => {
  test('TC-E2E-001: Complete COD purchase with two-step invoice @e2e @smoke', async ({
    page,
    homePage,
    productPage,
    cartPage,
    checkoutPage,
    invoicePage,
    billingAddress,
  }) => {
    await AuthHelper.registerAndLogin(page);
    await homePage.navigateToHome();
    await homePage.assertProductsDisplayed();
    await homePage.openProductByIndex(0);
    await productPage.assertProductDetailsVisible();
    await productPage.addToCart();
    await cartPage.openCart();
    await cartPage.assertCartNotEmpty();
    await cartPage.proceedToCheckout();
    await checkoutPage.completeCodCheckout(billingAddress);
    await invoicePage.assertInvoiceGenerated();
    const orderId = await invoicePage.getOrderId();
    expect(orderId.length).toBeGreaterThan(0);
  });

  test('TC-E2E-002: Login and logout flow @e2e @smoke', async ({ page, homePage }) => {
    await AuthHelper.registerAndLogin(page);
    await homePage.header.assertUserLoggedIn('Auto');
    await homePage.header.clickLogout();
    await homePage.header.assertUserLoggedOut();
  });

  test('TC-E2E-003: Register, login, and verify session @e2e @smoke', async ({
    page,
    homePage,
  }) => {
    await AuthHelper.registerAndLogin(page);
    await homePage.header.assertUserLoggedIn('Auto');
  });

  test('TC-E2E-004: Add multiple products to cart @e2e @regression', async ({
    page,
    homePage,
    productPage,
    cartPage,
  }) => {
    await AuthHelper.registerAndLogin(page);
    await homePage.navigateToHome();
    await homePage.openProductByIndex(0);
    await productPage.addToCart();
    await homePage.navigateToHome();
    await homePage.openProductByIndex(1);
    await productPage.addToCart();
    await cartPage.openCart();
    const count = await cartPage.getCartItemCount();
    expect(count).toBeGreaterThanOrEqual(1);
  });

  test('TC-E2E-005: COD checkout validates payment before confirm @e2e @regression', async ({
    page,
    homePage,
    productPage,
    cartPage,
    checkoutPage,
    billingAddress,
  }) => {
    await AuthHelper.registerAndLogin(page);
    await homePage.navigateToHome();
    await homePage.openProductByIndex(0);
    await productPage.addToCart();
    await cartPage.openCart();
    await cartPage.proceedToCheckout();
    await checkoutPage.proceedToBilling();
    await checkoutPage.fillBillingAddress(billingAddress);
    await checkoutPage.proceedToPayment();
    await checkoutPage.selectCashOnDelivery();
    await checkoutPage.validatePayment();
    await checkoutPage.assertPaymentValidated();
  });

  test('TC-E2E-006: Invalid credentials keep the customer signed out @e2e @negative @regression', async ({
    loginPage,
  }) => {
    await loginPage.openLoginPage();
    await loginPage.submitCredentials('not-a-customer@example.com', 'WrongPass!999');
    await loginPage.assertLoginRejected();
  });
});
