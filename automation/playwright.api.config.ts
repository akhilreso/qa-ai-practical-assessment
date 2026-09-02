import { defineConfig } from '@playwright/test';
import dotenv from 'dotenv';
import path from 'path';

dotenv.config({ path: path.resolve(__dirname, '.env') });

const ALLURE_RESULTS_DIR = path.resolve(__dirname, '../reports/allure-results');

export default defineConfig({
  testDir: './src/tests/api',
  timeout: 90000,
  fullyParallel: true,
  retries: 1,
  workers: 1,
  reporter: [
    ['list'],
    [
      'html',
      {
        outputFolder: '../reports/html/api',
        open: process.env.CI === 'true' || process.env.OPEN_HTML_REPORT === 'false' ? 'never' : 'always',
      },
    ],
    ['junit', { outputFile: '../reports/junit/api-results.xml' }],
    [
      'allure-playwright',
      {
        detail: true,
        resultsDir: ALLURE_RESULTS_DIR,
        suiteTitle: true,
      },
    ],
  ],
  use: {
    baseURL: process.env.API_BASE_URL || 'https://api.practicesoftwaretesting.com',
    extraHTTPHeaders: {
      Accept: 'application/json',
      'Content-Type': 'application/json',
    },
  },
});
