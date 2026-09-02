import { Address } from '../types';

export const defaultAddress: Address = {
  street: 'Autarboulevard',
  house_number: '1',
  city: 'Amsterdam',
  state: 'Noord-Holland',
  country: 'NL',
  postal_code: '1011AB',
};

export const invalidCredentials = [
  { email: '', password: 'valid', description: 'empty email' },
  { email: 'valid@example.com', password: '', description: 'empty password' },
  { email: 'invalid@example.com', password: 'wrongpass', description: 'invalid credentials' },
];

export const boundaryTestData = {
  maxEmailLength: 'a'.repeat(200) + '@test.com',
  minPasswordLength: '1',
  specialCharsEmail: 'user+test@example.com',
};

export const checkoutData = [
  { street: 'Street One', country: 'NL', city: 'Amsterdam', postal_code: '1011AB' },
  { street: 'Street Two', country: 'NL', city: 'Rotterdam', postal_code: '3011AA' },
  { street: 'Street Three', country: 'NL', city: 'Utrecht', postal_code: '3511AB' },
];
