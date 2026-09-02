# Project Information — QA AI Capability Exercise

**AI Tool:** Cursor (Agent mode)  
**Application:** [Toolshop](https://practicesoftwaretesting.com) / [API](https://api.practicesoftwaretesting.com)  
**Date:** August 2026

---

## Scope

| Tier | Count |
|------|-------|
| Manual | 8 |
| UI E2E | 6 |
| API | 8 |

**UI AC1:** Register → login → verify session  
**UI AC2:** Browse → cart → COD → Finish payment validation → Confirm invoice  
**API AC1:** Login → bearer token → current user → create cart  
**API AC2:** Products → cart → payment check → invoice (`billing_country: "TG"`)

---

## Tech stack

Playwright · TypeScript · Page Object Model · Allure · AJV schema validation

---

## Smoke / regression

| Tier | Smoke | Regression |
|------|-------|------------|
| Manual | TC-UI-001–004, TC-API-001 | TC-UI-005–006, TC-API-002 |
| UI | TC-E2E-001–003 | TC-E2E-004–006 |
| API | AUTH-001/002, PROD-001, CART-001, INV-001 | AUTH-003, CART-002, E2E-001 |

Run: `cd automation && npm run test:smoke`

---

## Part A — AI workflow (summary)

1. **Context:** Shared assessment guide, Toolshop URLs, AC1/AC2, 5–8 tests per tier  
2. **Requirements:** Mapped to RTM; retargeted from initial DemoBlaze bootstrap  
3. **Planning:** Smoke = critical path; regression = multi-item cart, negative login, API invoice E2E  
4. **Manual design:** 8 scenario-rich cases (COD two-action confirmation, My Invoices, API `TG`)  
5. **Automation:** POM + API clients; serial E2E; unique UI users and a documented API customer  
6. **Validation:** Ran tests after each change; fixed postcode lookup timing, catalog loading, invalid-login coverage, and transient invoice confirmation  
7. **Test data:** Unique UI email/password; runtime product/cart IDs; `ASSESSMENT_INVOICE_BILLING` constant  
8. **Debugging:** Traces on failure; API response logging  
9. **Not shared:** Real secrets or production credentials  
10. **Reuse:** `ai-prompts/` folder per lifecycle phase for audit trail  

Full prompt logs: [`ai-prompts/`](ai-prompts/)

---

## Execution evidence

- `evidence/reports/index.html` — committed HTML execution summary (Allure/JUnit/JSON are gitignored)

```bash
cd automation && npm run test:smoke && npm run test:regression
```

---

## Risks

| Risk | Mitigation |
|------|------------|
| Demo user locked (423) | Register unique user per run |
| Invoice API 4xx | Use ISO country code `TG` |
| Flaky checkout | Wait for enabled proceed button; fill full billing |
