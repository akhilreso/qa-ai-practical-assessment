export const TAGS = {
  SMOKE: '@smoke',
  REGRESSION: '@regression',
  SANITY: '@sanity',
  API: '@api',
  E2E: '@e2e',
  NEGATIVE: '@negative',
  BOUNDARY: '@boundary',
} as const;

export const CATEGORIES = ['Phones', 'Laptops', 'Monitors'] as const;

export const PRODUCTS = [
  'Samsung galaxy s6',
  'Nexus 6',
  'Sony Xperia z5',
  'HTC One M9',
  'MacBook air',
  'Dell i7 8gb',
  'Apple monitor 24',
] as const;

export const API_ENDPOINTS = {
  AUTH_LOGIN: '/auth/login',
  USERS: '/users',
  PRODUCTS: '/products',
  CATEGORIES: '/products/categories',
  CARTS: '/carts',
  ORDERS: '/orders',
} as const;

export const HTTP_STATUS = {
  OK: 200,
  CREATED: 201,
  BAD_REQUEST: 400,
  UNAUTHORIZED: 401,
  FORBIDDEN: 403,
  NOT_FOUND: 404,
  TOO_MANY_REQUESTS: 429,
} as const;
