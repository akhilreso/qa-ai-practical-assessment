import { test, expect } from '../../api/fixtures/api-fixtures';
import config from '../../config/environment';

/**
 * Toolshop API lifecycle — 8 tests (assessment scope: 5–8 per tier).
 * Maps to manual TC-API-001 / TC-API-002 and acceptance criteria AC1/AC2.
 */
test.describe('Toolshop API Lifecycle @api', () => {
  test('API-AUTH-001: Valid login returns bearer token @api @smoke', async ({
    authClient,
  }) => {
    const token = await authClient.login(
      config.credentials.email,
      config.credentials.password,
    );
    expect(token.access_token).toBeTruthy();
    expect(token.token_type).toBe('bearer');
  });

  test('API-AUTH-002: Get current user profile with token @api @smoke', async ({
    authenticatedAuth,
  }) => {
    const profile = await authenticatedAuth.getCurrentUser<{ email: string; first_name: string }>();
    expect(profile.email).toBeTruthy();
    expect(profile.first_name).toBeTruthy();
  });

  test('API-AUTH-003: Reject login with invalid password @api @negative @regression', async ({
    authClient,
  }) => {
    const response = await authClient.postRaw('/users/login', {
      email: config.credentials.email,
      password: 'WrongPass!999',
    });
    expect(response.status()).toBeGreaterThanOrEqual(400);
  });

  test('API-PROD-001: Fetch paginated products @api @smoke', async ({ productClient }) => {
    const response = await productClient.getProducts(1);
    expect(response.data.length).toBeGreaterThan(0);
    expect(response.data[0].name).toBeTruthy();
  });

  test('API-CART-001: Create cart for authenticated user @api @smoke', async ({
    authenticatedAuth,
    cartClient,
  }) => {
    const cart = await cartClient.createCart(authenticatedAuth.getAuthHeaders());
    expect(cart.id).toBeTruthy();
  });

  test('API-CART-002: Add product and verify cart contents @api @regression', async ({
    authenticatedAuth,
    cartClient,
    productClient,
  }) => {
    const headers = authenticatedAuth.getAuthHeaders();
    const products = await productClient.getAllProducts();
    const cart = await cartClient.createCart(headers);
    await cartClient.addProduct(cart.id, products[0].id, 1, headers);
    const fetched = await cartClient.getCartById(cart.id, headers);
    expect(fetched.id).toBe(cart.id);
    const items = fetched.cart_items ?? fetched.products ?? [];
    expect(items.length).toBeGreaterThan(0);
  });

  test('API-INV-001: Validate cash-on-delivery payment @api @smoke', async ({
    authenticatedAuth,
    invoiceClient,
  }) => {
    const result = await invoiceClient.validatePayment(
      'cash-on-delivery',
      authenticatedAuth.getAuthHeaders(),
    );
    expect(result.message).toMatch(/success/i);
  });

  test('API-E2E-001: Product to cart to invoice generation @api @regression @e2e', async ({
    authenticatedAuth,
    productClient,
    cartClient,
    invoiceClient,
  }) => {
    const headers = authenticatedAuth.getAuthHeaders();
    const products = await productClient.getAllProducts();
    const cart = await cartClient.createCart(headers);
    await cartClient.addProduct(cart.id, products[0].id, 1, headers);

    const payment = await invoiceClient.validatePayment('cash-on-delivery', headers);
    expect(payment.message).toMatch(/success/i);

    const invoice = await invoiceClient.createInvoice(cart.id, headers);
    expect(invoice.id).toBeTruthy();
    expect(invoice.invoice_number).toBeTruthy();
  });
});
