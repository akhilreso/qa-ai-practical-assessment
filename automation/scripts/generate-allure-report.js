#!/usr/bin/env node
/**
 * Generates a single unified Allure HTML report from allure-results,
 * bundles execution logs, deduplicates retry attempts, and opens the report.
 */
const { execSync, spawn } = require('child_process');
const fs = require('fs');
const path = require('path');

const ROOT = path.resolve(__dirname, '..');
const ALLURE_RESULTS = path.resolve(ROOT, '../reports/allure-results');
const LEGACY_ALLURE_RESULTS = path.join(ROOT, 'allure-results');
const ALLURE_REPORT = path.resolve(ROOT, '../reports/allure');
const LOGS_DIR = path.resolve(ROOT, '../logs');
const BUNDLED_LOGS_DIR = path.resolve(ROOT, '../reports/logs');
const EXECUTION_SUMMARY = path.resolve(ROOT, '../reports/execution-summary.json');
const RUN_METADATA = path.join(ALLURE_RESULTS, 'run-metadata.json');

const allureBin = path.join(ROOT, 'node_modules', '.bin', 'allure');
const shouldOpen = process.env.CI !== 'true' && process.env.OPEN_ALLURE_REPORT !== 'false';

function ensureDir(dir) {
  if (!fs.existsSync(dir)) {
    fs.mkdirSync(dir, { recursive: true });
  }
}

function copyFileSafe(src, dest) {
  fs.copyFileSync(src, dest);
}

function loadRunMetadata() {
  if (!fs.existsSync(RUN_METADATA)) {
    return { suites: [] };
  }
  try {
    return JSON.parse(fs.readFileSync(RUN_METADATA, 'utf-8'));
  } catch {
    return { suites: [] };
  }
}

function mergeLegacyResults() {
  if (!fs.existsSync(LEGACY_ALLURE_RESULTS)) {
    return 0;
  }

  ensureDir(ALLURE_RESULTS);
  const files = fs.readdirSync(LEGACY_ALLURE_RESULTS);
  let merged = 0;

  for (const file of files) {
    const src = path.join(LEGACY_ALLURE_RESULTS, file);
    const dest = path.join(ALLURE_RESULTS, file);
    if (fs.statSync(src).isFile() && !fs.existsSync(dest)) {
      copyFileSafe(src, dest);
      merged++;
    }
  }

  if (merged > 0) {
    console.log(`[Allure] Merged ${merged} result file(s) from legacy allure-results folder.`);
  }

  return merged;
}

function listResultFiles() {
  if (!fs.existsSync(ALLURE_RESULTS)) {
    return [];
  }
  return fs
    .readdirSync(ALLURE_RESULTS)
    .filter((file) => file.endsWith('-result.json'))
    .map((file) => path.join(ALLURE_RESULTS, file));
}

function isApiResult(result) {
  const fullName = result.fullName || '';
  const name = result.name || '';
  const labels = result.labels || [];
  const hasApiTag = labels.some((label) => label.name === 'tag' && label.value === 'api');
  const hasApiPath =
    fullName.includes('/api/') ||
    fullName.includes('.api.') ||
    labels.some((label) => (label.value || '').includes('/api/'));
  return hasApiTag || hasApiPath || /^API-/i.test(name);
}

function upsertLabel(result, labelName, labelValue) {
  const labels = result.labels || [];
  const existing = labels.find((label) => label.name === labelName);
  if (existing) {
    existing.value = labelValue;
  } else {
    labels.push({ name: labelName, value: labelValue });
  }
  result.labels = labels;
}

function enrichAllureResults() {
  const files = listResultFiles();
  let apiCount = 0;
  let uiCount = 0;

  for (const filePath of files) {
    const result = JSON.parse(fs.readFileSync(filePath, 'utf-8'));
    const apiTest = isApiResult(result);

    if (apiTest) {
      apiCount++;
      upsertLabel(result, 'parentSuite', 'API Tests');
      upsertLabel(result, 'epic', 'Toolshop API');
      upsertLabel(result, 'feature', result.labels?.find((l) => l.name === 'subSuite')?.value || 'API');
    } else {
      uiCount++;
      upsertLabel(result, 'parentSuite', 'E2E UI Tests');
      upsertLabel(result, 'epic', 'Toolshop UI');
      upsertLabel(result, 'feature', result.labels?.find((l) => l.name === 'subSuite')?.value || 'E2E');
    }

    fs.writeFileSync(filePath, JSON.stringify(result, null, 2));
  }

  if (files.length > 0) {
    console.log(`[Allure] Enriched results: ${apiCount} API, ${uiCount} UI test(s).`);
  }
}

function deduplicateAllureResults() {
  const files = listResultFiles();
  const grouped = new Map();

  for (const filePath of files) {
    const result = JSON.parse(fs.readFileSync(filePath, 'utf-8'));
    const key = result.historyId || `${result.fullName || ''}::${result.name || ''}`;
    const current = grouped.get(key);

    if (!current || (result.stop || 0) >= (current.result.stop || 0)) {
      grouped.set(key, { filePath, result });
    }
  }

  const keepFiles = new Set([...grouped.values()].map((entry) => entry.filePath));
  let removed = 0;

  for (const filePath of files) {
    if (!keepFiles.has(filePath)) {
      fs.unlinkSync(filePath);
      removed++;
    }
  }

  if (removed > 0) {
    console.log(
      `[Allure] Deduplicated retry results: ${files.length} -> ${keepFiles.size} unique test(s).`,
    );
  }

  return [...grouped.values()].map((entry) => entry.result);
}

function computeSummary(results) {
  const summary = {
    total: results.length,
    passed: 0,
    failed: 0,
    broken: 0,
    skipped: 0,
    api: 0,
    ui: 0,
    suites: loadRunMetadata().suites || [],
    generatedAt: new Date().toISOString(),
  };

  for (const result of results) {
    const status = result.status || 'unknown';
    if (status === 'passed') summary.passed++;
    else if (status === 'failed') summary.failed++;
    else if (status === 'broken') summary.broken++;
    else if (status === 'skipped') summary.skipped++;

    if (isApiResult(result)) summary.api++;
    else summary.ui++;
  }

  return summary;
}

function bundleExecutionLogs() {
  ensureDir(BUNDLED_LOGS_DIR);

  if (!fs.existsSync(LOGS_DIR)) {
    console.log('[Allure] No logs directory found, skipping log bundling.');
    return;
  }

  const logFiles = fs.readdirSync(LOGS_DIR).filter((f) => f.endsWith('.log'));
  if (logFiles.length === 0) {
    console.log('[Allure] No log files found to bundle.');
    return;
  }

  for (const logFile of logFiles) {
    copyFileSafe(path.join(LOGS_DIR, logFile), path.join(BUNDLED_LOGS_DIR, logFile));
  }

  const combinedLog = path.join(BUNDLED_LOGS_DIR, 'combined-execution.log');
  const combinedContent = logFiles
    .map((f) => {
      const content = fs.readFileSync(path.join(LOGS_DIR, f), 'utf-8');
      return `\n${'='.repeat(60)}\n=== ${f} ===\n${'='.repeat(60)}\n${content}`;
    })
    .join('\n');
  fs.writeFileSync(combinedLog, combinedContent);
  console.log(`[Allure] Bundled ${logFiles.length} log file(s) to reports/logs/`);
}

function writeEnvironmentProperties(summary) {
  ensureDir(ALLURE_RESULTS);
  const metadata = loadRunMetadata();
  const suites = metadata.suites || [];
  const isApiOnly = suites.length === 1 && suites[0] === 'api';
  const isUiOnly = suites.length === 1 && suites[0] === 'ui';
  const isUnified = suites.includes('api') && suites.includes('ui');
  const apiCount = summary.api ?? 0;
  const uiCount = summary.ui ?? 0;
  const inferredApiOnly = !isUnified && apiCount > 0 && uiCount === 0;
  const inferredUiOnly = !isUnified && uiCount > 0 && apiCount === 0;
  const apiOnly = isApiOnly || inferredApiOnly;
  const uiOnly = isUiOnly || inferredUiOnly;
  const unified = isUnified || (apiCount > 0 && uiCount > 0);

  const envLines = [
    `Environment=${process.env.ENV || 'qa'}`,
    `Test.Suite=${unified ? 'UI + API' : apiOnly ? 'API' : uiOnly ? 'UI' : suites.join(', ') || 'unknown'}`,
    `Test.Run.ID=${metadata.testRunId || process.env.TEST_RUN_ID || `run-${Date.now()}`}`,
    `Executed.At=${summary.generatedAt}`,
    `Executed.By=${process.env.USER || process.env.USERNAME || 'automation'}`,
    `CI=${process.env.CI || 'false'}`,
    `Total.Tests=${summary.total}`,
    `Passed=${summary.passed}`,
    `Failed=${summary.failed}`,
    `Skipped=${summary.skipped}`,
    `API.Tests=${summary.api}`,
    `UI.Tests=${summary.ui}`,
  ];

  if (apiOnly || unified) {
    envLines.push(`API.Base.URL=${process.env.API_BASE_URL || 'https://api.practicesoftwaretesting.com'}`);
  }
  if (uiOnly || unified) {
    envLines.push(`UI.Base.URL=${process.env.BASE_URL || 'https://practicesoftwaretesting.com'}`);
    envLines.push(`Browser=${process.env.BROWSER || 'chromium'}`);
  } else if (apiOnly) {
    envLines.push('Browser=Not Applicable (API only)');
  }

  fs.writeFileSync(path.join(ALLURE_RESULTS, 'environment.properties'), envLines.join('\n'));
}

function writeExecutorInfo(summary) {
  ensureDir(ALLURE_RESULTS);
  const metadata = loadRunMetadata();
  const executor = {
    name: 'Playwright Automation Framework',
    type: 'playwright',
    buildName: metadata.testRunId || process.env.TEST_RUN_ID || `build-${Date.now()}`,
    buildUrl: process.env.BUILD_URL || '',
    reportUrl: '',
    reportName: metadata.suites?.includes('api') && metadata.suites?.includes('ui')
      ? 'Unified UI + API Report'
      : metadata.suites?.[0] === 'api'
        ? 'API Test Report'
        : 'E2E UI Test Report',
  };
  fs.writeFileSync(path.join(ALLURE_RESULTS, 'executor.json'), JSON.stringify(executor, null, 2));

  ensureDir(path.dirname(EXECUTION_SUMMARY));
  fs.writeFileSync(EXECUTION_SUMMARY, JSON.stringify(summary, null, 2));
}

function writeCategories() {
  ensureDir(ALLURE_RESULTS);
  const categories = [
    {
      name: 'API test failures',
      matchedStatuses: ['failed', 'broken'],
      messageRegex: '.*',
      traceRegex: '.*api.*',
    },
    {
      name: 'UI test failures',
      matchedStatuses: ['failed', 'broken'],
      messageRegex: '.*',
      traceRegex: '.*(pages|HomePage|LoginPage|CartPage|ProductPage).*',
    },
    {
      name: 'Schema validation failures',
      matchedStatuses: ['failed', 'broken'],
      messageRegex: '.*[Ss]chema.*',
    },
    {
      name: 'Ignored tests',
      matchedStatuses: ['skipped'],
    },
  ];
  fs.writeFileSync(
    path.join(ALLURE_RESULTS, 'categories.json'),
    JSON.stringify(categories, null, 2),
  );
}

function generateReport() {
  mergeLegacyResults();
  const beforeCount = listResultFiles().length;

  if (beforeCount === 0) {
    console.error('[Allure] ERROR: No test result files (*-result.json) found in allure-results.');
    console.error(`[Allure] Expected path: ${ALLURE_RESULTS}`);
    console.error('[Allure] Ensure tests ran successfully and allure-playwright resultsDir is configured.');
    return { generated: false, summary: null };
  }

  const deduplicatedResults = deduplicateAllureResults();
  enrichAllureResults();
  const summary = computeSummary(deduplicatedResults);

  console.log(
    `[Allure] Final result set: ${summary.total} test(s) — ${summary.passed} passed, ${summary.failed} failed, ${summary.skipped} skipped (${summary.api} API, ${summary.ui} UI).`,
  );

  writeEnvironmentProperties(summary);
  writeExecutorInfo(summary);
  writeCategories();

  ensureDir(ALLURE_REPORT);

  console.log('[Allure] Generating unified HTML report...');
  execSync(`"${allureBin}" generate "${ALLURE_RESULTS}" -o "${ALLURE_REPORT}" --clean`, {
    stdio: 'inherit',
    cwd: ROOT,
  });

  console.log(`[Allure] Report generated at: ${ALLURE_REPORT}`);
  return { generated: true, summary };
}

function openReport() {
  if (!shouldOpen) {
    console.log('[Allure] Skipping browser open (CI mode or OPEN_ALLURE_REPORT=false).');
    return;
  }

  const indexHtml = path.join(ALLURE_REPORT, 'index.html');
  if (!fs.existsSync(indexHtml)) {
    console.error('[Allure] ERROR: index.html not found. Report generation may have failed.');
    return;
  }

  console.log('[Allure] Opening report in browser...');
  const command = process.platform === 'win32' ? 'npx.cmd' : 'npx';
  const child = spawn(command, ['allure', 'open', ALLURE_REPORT], {
    cwd: ROOT,
    stdio: 'inherit',
    detached: true,
    shell: false,
  });
  child.unref();
}

function main() {
  console.log('\n--- Allure Report Generation ---');
  bundleExecutionLogs();

  const { generated } = generateReport();
  if (generated) {
    openReport();
  }
  console.log('--- Allure Report Complete ---\n');
}

main();
