# Evidence Directory

Committed automation evidence is **HTML only**:

| File | Description |
|------|-------------|
| `reports/index.html` | Linked execution summary (open first) |
| `reports/ui-playwright-report.html` | Playwright HTML report: 6/6 UI passed |
| `reports/api-playwright-report.html` | Playwright HTML report: 8/8 API passed |

Runtime JSON, JUnit, Allure, logs, videos, and traces are gitignored. Regenerate reports locally:

```bash
cd automation && npm run test:e2e && npm run test:api
npm run report          # Playwright HTML (reports/html/)
npm run report:allure   # Allure HTML (reports/allure/) — local only
```
