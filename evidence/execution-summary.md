# Execution Summary

## Final verified runs

| Date | Suite | Result | Duration | Report |
|------|-------|--------|----------|--------|
| 2026-09-02 | UI E2E, Chromium | 6 passed, 0 failed | 1.6 minutes | `reports/ui-playwright-report.html` |
| 2026-09-02 | API | 8 passed, 0 failed | 22.6 seconds | `reports/api-playwright-report.html` |

TypeScript validation also passed with `npm run typecheck`.

## Commands

```bash
cd automation
npm ci
npx playwright install chromium
npm run typecheck
npm run test:e2e
npm run test:api
```

Node.js 20 or newer is required. The final verification used Node.js 22 to satisfy the installed Playwright runtime requirement.

## Important evidence

- `TC-E2E-001` passed the live product → cart → billing → COD validation → Confirm → invoice-number flow.
- `TC-E2E-006` passed invalid-login rejection.
- `API-E2E-001` passed product → cart → payment validation → invoice creation.
- No final retained Playwright report contains failed or skipped tests.

## Environment note

Earlier exploratory runs exposed intermittent catalog navigation, registration HTTP 500 responses, postcode lookup timing, and invoice confirmation delays. Those failed artifacts remain excluded from committed evidence; the causes and code corrections are recorded in `planning/debugging-log.md`.
