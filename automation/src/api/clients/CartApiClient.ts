import { APIRequestContext } from '@playwright/test';
import { BaseApiClient } from './BaseApiClient';
import { Cart } from '../../types';

export class CartApiClient extends BaseApiClient {
  constructor(request: APIRequestContext, baseUrl: string) {
    super(request, baseUrl);
  }

  async createCart(authHeaders: Record<string, string> = {}): Promise<{ id: string }> {
    return this.post<{ id: string }>('/carts', {}, authHeaders);
  }

  async addProduct(
    cartId: string,
    productId: string,
    quantity = 1,
    authHeaders: Record<string, string> = {},
  ): Promise<Cart> {
    return this.post<Cart>(`/carts/${cartId}`, { product_id: productId, quantity }, authHeaders);
  }

  async getCartById(cartId: string, authHeaders: Record<string, string> = {}): Promise<Cart> {
    return this.get<Cart>(`/carts/${cartId}`, authHeaders);
  }

  async updateQuantity(
    cartId: string,
    productId: string,
    quantity: number,
    authHeaders: Record<string, string> = {},
  ): Promise<Cart> {
    return this.put<Cart>(
      `/carts/${cartId}/product/quantity`,
      { product_id: productId, quantity },
      authHeaders,
    );
  }

  async removeProduct(
    cartId: string,
    productId: string,
    authHeaders: Record<string, string> = {},
  ): Promise<void> {
    await this.delete(`/carts/${cartId}/product/${productId}`, authHeaders);
  }
}
