import dotenv from 'dotenv';
import path from 'path';
import { Environment } from '../types';

dotenv.config({ path: path.resolve(__dirname, '../../.env') });

export const config = {
  baseUrl: process.env.BASE_URL || 'https://practicesoftwaretesting.com',
  apiBaseUrl: process.env.API_BASE_URL || 'https://api.practicesoftwaretesting.com',
  env: (process.env.ENV || 'qa') as Environment,
  headless: process.env.HEADLESS !== 'false',
  timeouts: {
    default: parseInt(process.env.DEFAULT_TIMEOUT || '30000', 10),
    navigation: parseInt(process.env.NAVIGATION_TIMEOUT || '60000', 10),
    api: parseInt(process.env.API_TIMEOUT || '15000', 10),
  },
  retry: {
    count: parseInt(process.env.RETRY_COUNT || '2', 10),
    delayMs: parseInt(process.env.RETRY_DELAY_MS || '1000', 10),
  },
  credentials: {
    email: process.env.TEST_USER_EMAIL || 'customer2@practicesoftwaretesting.com',
    password: process.env.TEST_USER_PASSWORD || 'welcome01',
    adminEmail: process.env.ADMIN_EMAIL || 'admin@practicesoftwaretesting.com',
    adminPassword: process.env.ADMIN_PASSWORD || 'welcome01',
    registerPassword: process.env.TEST_REGISTER_PASSWORD || 'Welcome@123',
  },
  reporting: {
    allureResultsDir: process.env.ALLURE_RESULTS_DIR || '../reports/allure-results',
    screenshotOnFailure: process.env.SCREENSHOT_ON_FAILURE === 'true',
    videoOnFailure: process.env.VIDEO_ON_FAILURE === 'true',
    traceOnFailure: process.env.TRACE_ON_FAILURE === 'true',
  },
  logging: {
    level: process.env.LOG_LEVEL || 'info',
    dir: process.env.LOG_DIR || '../logs',
  },
  workers: parseInt(process.env.WORKERS || '4', 10),
} as const;

export default config;
