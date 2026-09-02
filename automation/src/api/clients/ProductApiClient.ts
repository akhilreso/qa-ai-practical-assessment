import { APIRequestContext } from '@playwright/test';
import { BaseApiClient } from './BaseApiClient';
import { Product, ProductListResponse } from '../../types';

export class ProductApiClient extends BaseApiClient {
  constructor(request: APIRequestContext, baseUrl: string) {
    super(request, baseUrl);
  }

  async getProducts(page = 1): Promise<ProductListResponse> {
    return this.get<ProductListResponse>(`/products?page=${page}`);
  }

  async getAllProducts(): Promise<Product[]> {
    const response = await this.getProducts(1);
    return response.data;
  }

  async getProductById(id: string): Promise<Product> {
    return this.get<Product>(`/products/${id}`);
  }

  async getBrands(): Promise<Array<{ id: string; name: string }>> {
    return this.get<Array<{ id: string; name: string }>>('/brands');
  }

  async getCategories(): Promise<Array<{ id: string; name: string; slug: string }>> {
    return this.get<Array<{ id: string; name: string; slug: string }>>('/categories/tree');
  }
}
