# Toolshop Requirements and Planning

## Evidence classification

- **FACT:** The target is Toolshop Sprint 5 at `practicesoftwaretesting.com`; the API reports version 5.0.
- **FACT:** The live UI exposes `data-test` hooks for catalog, authentication, cart, checkout, and payment controls.
- **FACT:** The live OpenAPI contract exposes users/login, users/me, products, carts, payment/check, and invoices.
- **FACT:** Checkout uses a payment-validation action followed by a separate invoice-confirmation action.
- **ASSUMPTION:** Chromium is sufficient for this assessment’s execution evidence.
- **DECISION:** Limit scope to 8 manual, 6 UI, and 8 API cases split by smoke/regression tags.
- **DECISION:** Use TypeScript on Node.js because the submitted Playwright framework is already TypeScript.

## Requirements

| ID | Requirement | Priority | Source |
|----|-------------|----------|--------|
| REQ-UI-01 | Customer can register, log in, log out, and remain signed out after invalid credentials | Critical | Live UI |
| REQ-UI-02 | Customer can browse products and add one or more available products to a cart | Critical | Live UI |
| REQ-UI-03 | Customer can proceed through cart, sign-in, billing, and COD payment | Critical | Live UI |
| REQ-UI-04 | Checkout validates payment first, then requires Confirm to create/view the invoice | Critical | Assessment requirement and live UI |
| REQ-API-01 | Valid login returns a bearer token and `/users/me` returns the authenticated profile | Critical | Live OpenAPI |
| REQ-API-02 | Invalid credentials are rejected | High | Live OpenAPI |
| REQ-API-03 | Products return a non-empty paginated contract | High | Live OpenAPI/API |
| REQ-API-04 | A cart can be created, populated, and retrieved | Critical | Live OpenAPI/API |
| REQ-API-05 | COD payment can be validated and an authenticated cart can create an invoice | Critical | Live OpenAPI/API |

Full mappings are in `planning/requirement-traceability-matrix.md`.

## Core scope

### UI — 6 cases

- Smoke: `TC-E2E-001` through `TC-E2E-003`
- Regression: `TC-E2E-004` through `TC-E2E-006`
- Revenue-critical path: product → cart → billing → COD validation → Confirm → invoice number

### API — 8 cases

- Smoke: `API-AUTH-001`, `API-AUTH-002`, `API-PROD-001`, `API-CART-001`, `API-INV-001`
- Regression: `API-AUTH-003`, `API-CART-002`, `API-E2E-001`

### Manual — 8 cases

The CSV includes registration, login/profile, cart/COD checkout, the two-action invoice rule, invoice history, invalid authentication, and API lifecycles.

## Risk analysis

| Risk | Impact | Mitigation |
|------|--------|------------|
| Shared live environment is intermittently slow | False UI/API failures | Web-first waits at business boundaries; retry catalog navigation, not assertions |
| Postcode lookup asynchronously rewrites billing fields | Checkout button remains disabled | Wait for lookup completion and restore required house number before proceeding |
| Registration intermittently returns HTTP 500 | Unstable API suite and account pollution | API auth cases use documented test credentials; UI registration remains uniquely generated |
| Product IDs and stock change | Brittle data | Discover products at runtime and avoid fixed IDs/prices |
| Invoice creation is non-idempotent | Duplicate invoices | One UI test creates an invoice; second checkout test stops after payment validation |
| Invoice API may fail transiently after Confirm | Stuck payment UI | Retry Confirm once only when confirmation did not appear and button remains visible |
| Shared account/cart collisions | State leakage | New browser context per test and new cart per API lifecycle |
| Reports or logs expose test data | Privacy issue | Use synthetic users and do not commit `.env`, tokens, traces, or runtime logs |

## Unknowns and limitations

- A cross-browser matrix is not executed; Chromium is the evidence browser.
- Public environment availability and rate limiting are outside repository control.
- Test-created users and invoices cannot be deleted through the customer-facing workflow.
- The assessment’s proprietary definition of “Prism Framework” was not supplied; this project uses the requested layered pages/components/fixtures/API-client structure.

## Entry criteria

- Node.js 20 or newer
- Chromium installed through Playwright
- UI and API reachable
- Optional `.env` created from `automation/.env.example`

## Exit criteria

- TypeScript check passes.
- UI suite reports 6/6 passed.
- API suite reports 8/8 passed.
- Manual, automated, and requirement IDs are traceable.
- Committed execution evidence contains no failed tests.
- Prompt, debugging, and reflection artifacts describe AI use and human validation.

## Out of scope

Admin/PIM, reports, TOTP/social login, rentals, product comparison, file upload, performance, security penetration testing, accessibility certification, localization, and exhaustive browsers.
