# Toolshop QA Automation — Assessment Submission

Playwright + TypeScript automation for the [QA AI Capability Exercise](https://practicesoftwaretesting.com).

| Tier | Count | Location |
|------|-------|----------|
| Manual | 8 | `FunctionalTestCase.csv`, `manual-test-suite/` |
| UI E2E | 6 | `automation/src/tests/e2e/purchase-flow.spec.ts` |
| API | 8 | `automation/src/tests/api/toolshop-lifecycle.spec.ts` |

**SUT:** UI `https://practicesoftwaretesting.com` · API `https://api.practicesoftwaretesting.com`

---

## Quick start

```bash
cd automation
npm ci
cp .env.example .env
npx playwright install chromium
npm run test:smoke
```

| Command | What it runs |
|---------|----------------|
| `npm run test:e2e` | All 6 UI tests |
| `npm run test:api` | All 8 API tests |
| `npm run test:smoke` | Smoke-tagged UI + API |
| `npm run test:regression` | Regression-tagged UI + API |
| `npm run report:allure` | Generate Allure from last run |

Reports (local, gitignored): `reports/html/`, `reports/allure/`, `reports/junit/`  
Committed evidence: `evidence/reports/index.html`, `ui-playwright-report.html`, and `api-playwright-report.html`

---

## Repository layout

```
QA-Automation-Framework/
├── automation/           # Playwright framework (UI + API)
├── manual-test-suite/    # 8 manual test cases
├── ai-prompts/           # AI prompt history (assessment)
├── planning/             # RTM, debugging log, review/reflection
├── evidence/             # Passing Playwright HTML reports and summary
├── project-info.md       # Part A AI workflow
├── requirements-and-planning.md
└── FunctionalTestCase.csv
```

---

## Assessment deliverables

- **AC1 UI:** Register, login, profile/session, invalid login → `TC-E2E-002`, `TC-E2E-003`, `TC-E2E-006`
- **AC2 UI:** Cart, COD, payment validation then invoice Confirm → `TC-E2E-001`
- **AC1 API:** Login, token, current user, cart → `API-AUTH-*`, `API-CART-001`
- **AC2 API:** Products, cart, invoice (`billing_country: TG`) → `API-E2E-001`

See `planning/requirement-traceability-matrix.md` for full mapping.

---

## Prerequisites

- Node.js 20+
- Network access to Toolshop UI and API

## Design and evidence

- Page/component objects: `automation/src/pages/`, `automation/src/components/`
- API clients and fixtures: `automation/src/api/`
- Test data: `test-data-strategy.md`
- Requirements and risks: `requirements-and-planning.md`
- Traceability: `planning/requirement-traceability-matrix.md`
- AI history: `ai-prompts/`
- Open passing reports: `evidence/reports/index.html`

The target is a shared public environment. Tests use unique UI users, runtime product/cart IDs, bounded waits, and no global reset. Private values belong only in `automation/.env`, which is ignored.
