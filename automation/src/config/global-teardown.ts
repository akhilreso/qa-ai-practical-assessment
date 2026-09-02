import { FullConfig } from '@playwright/test';
import { Logger } from '../utils/logger';

async function globalTeardown(_config: FullConfig): Promise<void> {
  const logger = Logger.getInstance();
  logger.info('Global teardown started', { testRunId: process.env.TEST_RUN_ID });
  logger.info('Global teardown completed - Allure results ready for report generation');
}

export default globalTeardown;
