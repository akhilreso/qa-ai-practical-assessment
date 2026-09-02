import { test as base } from '@playwright/test';
import { AuthApiClient } from '../clients/AuthApiClient';
import { ProductApiClient } from '../clients/ProductApiClient';
import { CartApiClient } from '../clients/CartApiClient';
import { InvoiceApiClient } from '../clients/InvoiceApiClient';
import config from '../../config/environment';

const API_BASE_URL = process.env.API_BASE_URL || config.apiBaseUrl;

type ApiFixtures = {
  authClient: AuthApiClient;
  productClient: ProductApiClient;
  cartClient: CartApiClient;
  invoiceClient: InvoiceApiClient;
  authenticatedAuth: AuthApiClient;
};

export const test = base.extend<ApiFixtures>({
  authClient: async ({ request }, use) => {
    await use(new AuthApiClient(request, API_BASE_URL));
  },
  productClient: async ({ request }, use) => {
    await use(new ProductApiClient(request, API_BASE_URL));
  },
  cartClient: async ({ request }, use) => {
    await use(new CartApiClient(request, API_BASE_URL));
  },
  invoiceClient: async ({ request }, use) => {
    await use(new InvoiceApiClient(request, API_BASE_URL));
  },
  authenticatedAuth: async ({ request }, use) => {
    const client = new AuthApiClient(request, API_BASE_URL);
    await client.login(config.credentials.email, config.credentials.password);
    await use(client);
    client.clearToken();
  },
});

export { expect } from '@playwright/test';
