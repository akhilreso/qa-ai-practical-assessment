# AI Prompts — Test Design

---

## Prompt 1: Manual test suite (8 cases)

**Prompt:**
```
Design 8 manual test cases for Toolshop assessment:
- TC-UI-001–006: registration, login, profile, full COD + double invoice confirm, My Invoices, invalid login
- TC-API-001–002: API auth/cart lifecycle, API product-to-invoice lifecycle

Include: ID, priority, severity, steps, expected results, tags (@smoke / @regression).
Output FunctionalTestCase.csv and manual-test-suite/ JSON/CSV with automation mapping.
```

**Why:** Assessment requires focused manual coverage, not a 268-case generic catalog.

**Outcome:** `FunctionalTestCase.csv`, `manual-test-suite/manual-test-cases.csv`, `.json`, `README.md`.

---

## Prompt 2: UI E2E suite (6 tests)

**Prompt:**
```
Create 6 Playwright E2E tests in purchase-flow.spec.ts:
1. COD purchase + two-step invoice (@smoke)
2. Login/logout (@smoke)
3. Register + session (@smoke)
4. Multiple products in cart (@regression)
5. COD validate payment before confirm (@regression)
6. Invalid credentials remain on login and show an error (@regression)

Use POM fixtures, AuthHelper.registerAndLogin, no networkidle.
```

**Why:** Covers UI AC1/AC2 within 5–8 test limit with clear smoke vs regression split.

**Outcome:** `automation/src/tests/e2e/purchase-flow.spec.ts` (6 tests, serial mode).

---

## Prompt 3: API lifecycle suite (8 tests)

**Prompt:**
```
Consolidate API tests into toolshop-lifecycle.spec.ts (8 tests):
- Auth: valid login+token, GET /users/me, invalid password
- Products: paginated list
- Cart: create, add product
- Invoice: COD payment check, full E2E invoice

Tag @smoke for critical path; @regression for negative and full lifecycle.
Remove old auth/cart/products/negative/schema split specs.
```

**Why:** Single maintainable spec matching manual TC-API-001/002 and API AC1/AC2.

**Outcome:** `toolshop-lifecycle.spec.ts`; deleted 42-test multi-folder layout.

---

## Prompt 4: Smoke vs regression matrix

**Prompt:**
```
Define smoke/regression tags:
Manual: smoke = TC-UI-001–004, TC-API-001; regression = TC-UI-005–006, TC-API-002
UI: smoke = TC-E2E-001–003; regression = TC-E2E-004–006
API: smoke = AUTH-001/002, PROD-001, CART-001, INV-001; regression = AUTH-003, CART-002, E2E-001

Add npm scripts test:smoke and test:regression for UI + API.
```

**Why:** CI and assessment rubric require tag-based selective execution.

**Outcome:** Tags on all specs; `package.json` scripts `test:smoke`, `test:regression`.
