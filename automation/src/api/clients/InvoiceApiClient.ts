import { APIRequestContext } from '@playwright/test';
import { BaseApiClient } from './BaseApiClient';
import { Invoice } from '../../types';

/** Assessment-documented billing payload for POST /invoices */
export const ASSESSMENT_INVOICE_BILLING = {
  billing_street: 'Zoey Shore',
  billing_city: 'Hesselbury',
  billing_state: 'Florida',
  billing_country: 'TG',
  billing_postal_code: '1234AA',
} as const;

export class InvoiceApiClient extends BaseApiClient {
  constructor(request: APIRequestContext, baseUrl: string) {
    super(request, baseUrl);
  }

  async validatePayment(
    paymentMethod = 'cash-on-delivery',
    authHeaders: Record<string, string> = {},
  ): Promise<{ message: string }> {
    return this.post<{ message: string }>(
      '/payment/check',
      { payment_method: paymentMethod, payment_details: {} },
      authHeaders,
    );
  }

  async createInvoice(
    cartId: string,
    authHeaders: Record<string, string>,
    overrides: Partial<typeof ASSESSMENT_INVOICE_BILLING> = {},
  ): Promise<Invoice> {
    return this.post<Invoice>(
      '/invoices',
      {
        cart_id: cartId,
        payment_method: 'cash-on-delivery',
        payment_details: {},
        ...ASSESSMENT_INVOICE_BILLING,
        ...overrides,
      },
      authHeaders,
    );
  }

  async getInvoice(invoiceId: string, authHeaders: Record<string, string>): Promise<Invoice> {
    return this.get<Invoice>(`/invoices/${invoiceId}`, authHeaders);
  }

  async getInvoices(
    authHeaders: Record<string, string>,
  ): Promise<Invoice[] | { data: Invoice[] }> {
    return this.get<Invoice[] | { data: Invoice[] }>('/invoices', authHeaders);
  }
}
