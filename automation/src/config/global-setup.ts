import { FullConfig } from '@playwright/test';
import { Logger } from '../utils/logger';

async function globalSetup(_config: FullConfig): Promise<void> {
  const logger = Logger.getInstance();
  logger.info('Global setup started', {
    env: process.env.ENV || 'qa',
    baseUrl: process.env.BASE_URL,
  });
  process.env.TEST_RUN_ID = `run-${Date.now()}`;
  logger.info('Global setup completed', { testRunId: process.env.TEST_RUN_ID });
}

export default globalSetup;
