# AI Prompts — Requirements and Planning

Prompts used with **Cursor Agent** to align the repository with the QA AI Capability Exercise (Toolshop).

---

## Prompt 1: Assessment scope clarification

**Prompt:**
```
We are completing the QA AI Capability Exercise for Practice Software Testing (Toolshop).
UI: https://practicesoftwaretesting.com
API: https://api.practicesoftwaretesting.com

Acceptance criteria:
- UI AC1: Register, login, verify profile/session
- UI AC2: Browse, cart, COD checkout, confirm invoice TWICE
- API AC1: Login, bearer token, current user, create cart
- API AC2: Products, add to cart, validate payment, generate invoice (billing_country: "TG")

Constraint: 5–8 test cases per tier (manual, UI, API), including @smoke and @regression tags.
Map requirements to RTM and trim over-scoped suites.
```

**Why:** Original repo targeted DemoBlaze/FakeStore with 268 manual and 69 API tests. This prompt reset scope to assessment limits.

**Outcome:** `requirements-and-planning.md` assumptions updated; manual suite reduced to 8 cases; API consolidated to 8 tests.

---

## Prompt 2: Retarget SUT and environment

**Prompt:**
```
Retarget the Playwright framework from DemoBlaze/FakeStore to Toolshop.
Update playwright.config.ts, playwright.api.config.ts, .env.example, locators, page objects,
API clients, and CI URLs. Use data-test attributes from Toolshop UI.
Do not hardcode private secrets; use unique UI registrations and allow API demo credentials to be overridden through `.env`.
```

**Why:** All automation must run against the assessment application, not the bootstrap demo apps.

**Outcome:** Config, POM, API clients (`InvoiceApiClient`), and E2E purchase flow aligned to Toolshop.

---

## Prompt 3: Risk and mitigation planning

**Prompt:**
```
List risks for Toolshop automation: locked default user (423), flaky checkout billing step,
invoice API requiring ISO country code TG, rate limits on registration API.
Propose mitigations in requirements-and-planning.md and project-info.md.
```

**Why:** Document known blockers discovered during live test runs.

**Outcome:** Unique UI registration; documented API customer with environment override; `ASSESSMENT_INVOICE_BILLING` constant; serial E2E mode.
