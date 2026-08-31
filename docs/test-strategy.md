# Test Strategy

## Objective

Provide compact, maintainable evidence that the Toolshop catalog, cart, authentication, checkout, and selected REST contracts work for core customer scenarios.

## Test levels

### Manual functional testing

Eight scenarios cover the broadest business surface: discovery, stock/detail, cart, login, registration validation, invoice checkout, favorites authorization, and contact validation.

### UI automation

Six Playwright cases focus on behavior visible to a customer. Page and component objects hold navigation and interaction details; specifications retain assertions and business intent.

### API automation

Seven Playwright request-context cases validate service health, product contracts, search, detail errors, cart lifecycle, authenticated identity, and authentication/authorization failures.

## Suite classification

- `@smoke`: deployment health and critical buying path
- `@regression`: focused negative, edge, or supporting behavior
- `@ui`: browser automation
- `@api`: direct API automation

A test may carry both smoke and regression relevance only when it is the single canonical coverage of a critical behavior. Duplicate scenarios are avoided.

## Execution model

- Chromium is the initial evidence browser.
- Independent tests may run in parallel.
- Authenticated checkout runs serially to reduce shared-account collisions.
- Each API cart case creates and cleans up its own cart.
- Product IDs are discovered from current API responses.
- Assertions use stable business invariants, not volatile counts, prices, or seeded identifiers.

## Environments

Defaults target:

- `UI_BASE_URL=https://practicesoftwaretesting.com`
- `API_BASE_URL=https://api.practicesoftwaretesting.com`

Environment variables can override URLs and documented demo-user credentials. No private secret values are committed.

## Reporting and evidence

Playwright uses list output during execution and an HTML report written to `evidence/playwright-report`. Screenshots and traces are captured on failure for debugging. A final clean passing report and selected invoice screenshot are retained as evidence.

## Out of scope

Admin/PIM, reports, rentals, comparison, social login, TOTP, file attachments, visual regression, accessibility auditing, performance, mobile, and exhaustive browser compatibility.
