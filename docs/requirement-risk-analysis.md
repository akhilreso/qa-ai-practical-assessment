# Requirement and Risk Analysis

## Confirmed requirements

| ID | Requirement | Source | Priority |
| --- | --- | --- | --- |
| R-01 | Customers can discover products through catalog browsing, search, sort, and filters. | Live UI and API | High |
| R-02 | Product details expose identity, description, price, category, brand, and stock-related data. | Live UI/API | High |
| R-03 | Customers can add products to a cart and manage quantities. | UI routes and cart API | Critical |
| R-04 | Registered customers can authenticate and access protected customer data. | Live OpenAPI | Critical |
| R-05 | Checkout progresses through cart, identity, address, payment validation, and invoice creation. | UI and API contracts | Critical |
| R-06 | Payment must first be confirmed and a second completion action must then generate/view the invoice. | Assessment brief; implementation must validate live behavior | Critical |
| R-07 | API consumers receive documented status codes and response structures. | Live OpenAPI 3.2 document | High |
| R-08 | Final evidence uses Playwright HTML reports and useful screenshots, with passing tests. | Assessment brief | High |

## Scope decisions

- **DECISION:** Automate six UI and seven API cases, with smoke and regression tags.
- **DECISION:** Use one authenticated invoice flow as the revenue-critical UI journey.
- **DECISION:** Cover status, products, search, detail, carts, valid authentication, and negative authorization through the API.
- **DECISION:** Keep registration, contact, favorites, and broader validation primarily in the manual suite to avoid unnecessary shared-environment mutation.
- **DECISION:** Do not call the public `/refresh` endpoint because it resets shared data.

## Risk assessment

| Risk | Likelihood | Impact | Mitigation |
| --- | --- | --- | --- |
| Shared products, stock, IDs, or prices change | High | High | Discover suitable products at runtime and assert invariant fields instead of exact inventory values. |
| Shared demo account has concurrent activity | Medium | High | Use isolated browser contexts, avoid parallel checkout, and assert only the invoice created by the current flow. |
| Cart/invoice operations leave state behind | High | Medium | Create a unique cart per test and delete carts where supported; minimize invoice creation to one test. |
| Cloudflare, latency, throttling, or async invoice generation | Medium | High | Use Playwright web-first assertions, contract-aware request retries only for safe reads, and generous action-specific timeouts. |
| UI selectors or labels change | Medium | High | Prefer `data-test`, role, label, and visible-name selectors; centralize selectors in page/component objects. |
| Fixed credentials or personal test data leak | Low | High | Keep private secrets out of Git, use documented demo data or environment variables, and use synthetic checkout details. |
| OpenAPI status documentation differs from runtime | Medium | Medium | Validate against live behavior and document discrepancies instead of forcing conventional expectations. |
| Final reports capture personal or failed-run data | Medium | Medium | Use synthetic data, curate screenshots, and retain a clean all-passing final report. |
| Undefined “Prism Framework” rubric | High | Medium | Use an explicit layered interpretation and request rubric confirmation before claiming strict compliance. |

## Assumptions to validate

- The normal Sprint 5 environment remains the assessment target.
- Chromium execution is sufficient for core evidence.
- The official demo customer remains available and resettable enough for authentication tests.
- Checkout supports a stable payment method suitable for deterministic automation.
- The invoice completion flow exposes two distinct enabled actions and a verifiable invoice number.

## Exit criteria

- Five to eight reviewed cases exist in each of the manual, UI, and API suites.
- Smoke and regression selections are independently runnable.
- All final UI and API runs pass in Chromium.
- The invoice test proves both required actions and captures non-sensitive evidence.
- Documentation records confirmed facts, assumptions, decisions, limitations, debugging, and AI review.
