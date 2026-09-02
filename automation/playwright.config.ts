import { defineConfig, devices } from '@playwright/test';
import dotenv from 'dotenv';
import path from 'path';

dotenv.config({ path: path.resolve(__dirname, '.env') });

const baseURL = process.env.BASE_URL || 'https://practicesoftwaretesting.com';
const retries = parseInt(process.env.RETRY_COUNT || '2', 10);
const workers = parseInt(process.env.WORKERS || '4', 10);
const headless = process.env.HEADLESS !== 'false';
const ALLURE_RESULTS_DIR = path.resolve(__dirname, '../reports/allure-results');

export default defineConfig({
  testDir: './src/tests/e2e',
  fullyParallel: true,
  forbidOnly: !!process.env.CI,
  retries: process.env.CI ? retries : 0,
  workers: 1,
  reporter: [
    ['list'],
    [
      'html',
      {
        outputFolder: '../reports/html',
        open: process.env.CI === 'true' || process.env.OPEN_HTML_REPORT === 'false' ? 'never' : 'always',
      },
    ],
    ['junit', { outputFile: '../reports/junit/results.xml' }],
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
    baseURL,
    trace: process.env.TRACE_ON_FAILURE === 'true' ? 'retain-on-failure' : 'on-first-retry',
    screenshot: process.env.SCREENSHOT_ON_FAILURE === 'true' ? 'only-on-failure' : 'off',
    video: process.env.VIDEO_ON_FAILURE === 'true' ? 'retain-on-failure' : 'off',
    actionTimeout: parseInt(process.env.DEFAULT_TIMEOUT || '30000', 10),
    navigationTimeout: parseInt(process.env.NAVIGATION_TIMEOUT || '60000', 10),
    headless,
    viewport: { width: 1280, height: 720 },
    ignoreHTTPSErrors: true,
  },
  projects: [
    {
      name: 'chromium',
      use: { ...devices['Desktop Chrome'] },
    },
  ],
  outputDir: '../test-results',
  globalSetup: require.resolve('./src/config/global-setup.ts'),
  globalTeardown: require.resolve('./src/config/global-teardown.ts'),
});
