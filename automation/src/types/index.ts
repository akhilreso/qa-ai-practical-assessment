export interface UserCredentials {
  email: string;
  password: string;
  firstName?: string;
  lastName?: string;
}

export interface Product {
  id: string;
  name: string;
  price: number;
  description: string;
  category?: { id: string; name: string; slug: string };
  brand?: { id: string; name: string };
  in_stock?: boolean;
}

export interface ProductListResponse {
  data: Product[];
  current_page: number;
  last_page: number;
  total: number;
}

export interface CartItem {
  product_id: string;
  quantity: number;
}

export interface Cart {
  id: string;
  products?: CartItem[];
  cart_items?: Array<{ product: Product; quantity: number }>;
}

export interface AuthToken {
  access_token: string;
  token_type: string;
  expires_in: number;
}

export interface Invoice {
  id: string;
  invoice_number: string;
  status: string;
  total: number;
  subtotal?: number;
}

export interface Address {
  street: string;
  house_number: string;
  city: string;
  state: string;
  country: string;
  postal_code: string;
}

export interface ApiResponse<T> {
  data: T;
  status: number;
  headers: Record<string, string>;
}

export interface TestTags {
  smoke?: boolean;
  regression?: boolean;
  sanity?: boolean;
  api?: boolean;
}

export type BrowserName = 'chromium' | 'firefox' | 'webkit';
export type Environment = 'dev' | 'qa' | 'staging' | 'prod';
export type LogLevel = 'debug' | 'info' | 'warn' | 'error';
