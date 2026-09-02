import { Product } from '../types';

export class ProductFactory {
  static createFakeProduct(overrides: Partial<Product> = {}): Product {
    const id = overrides.id ?? `prod-${Date.now()}`;
    return {
      id,
      name: overrides.name ?? `Test Product ${id}`,
      price: overrides.price ?? parseFloat((Math.random() * 500 + 10).toFixed(2)),
      description: overrides.description ?? 'Enterprise test product description',
      category: overrides.category ?? { id: 'cat-1', name: 'Hand Tools', slug: 'hand-tools' },
      in_stock: overrides.in_stock ?? true,
    };
  }

  static createProductList(count: number): Product[] {
    return Array.from({ length: count }, (_, i) =>
      ProductFactory.createFakeProduct({ id: `prod-${i + 1}` }),
    );
  }
}
