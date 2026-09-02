# Toolshop Test-Data Strategy

## Principles

- Generate data only when isolation requires it.
- Discover volatile product and cart IDs at runtime.
- Keep private credentials and tokens out of Git and reports.
- Avoid destructive environment resets and unnecessary shared data.

## UI data

| Data | Strategy | Implementation |
|------|----------|----------------|
| Registered customer | Unique email/password for each test | `AuthHelper.registerAndLogin`, `generateUniqueEmail` |
| Name | Synthetic `Auto Tester` | `AuthHelper` |
| Billing address | Known valid Netherlands values | `billingAddress` fixture |
| Product | First currently displayed product | `HomePage.openProductByIndex` |
| Cart/session | Fresh browser context and session storage per test | Playwright fixtures |

The Netherlands postcode lookup is asynchronous and may replace address fields. `CheckoutPage.fillBillingAddress` waits for this behavior and restores the required house number before continuing.

## API data

| Data | Strategy | Reason |
|------|----------|--------|
| Authentication | Documented Toolshop customer, overridable through `.env` | Avoid unstable registration and account proliferation |
| Product ID | Read current `/products` response | Seed IDs can change |
| Cart ID | Create a new cart for each cart lifecycle | Prevent collisions |
| Invoice billing | Fixed synthetic payload with ISO country `TG` | Matches the validated contract |
| Invalid password | Clearly invalid synthetic value | Negative authentication without account mutation |

## Configuration

`automation/.env.example` documents supported variables. Local `.env` files are ignored.

- `BASE_URL`
- `API_BASE_URL`
- `TEST_USER_EMAIL`
- `TEST_USER_PASSWORD`
- timeouts, retries, and evidence controls

The repository defaults are the application’s published demo credentials, not private project secrets. CI should override them if a dedicated assessment account is available.

## Cleanup and side effects

- Browser contexts are destroyed by Playwright after each test.
- API clients clear in-memory bearer tokens.
- Carts are uniquely created, but the public API lifecycle does not rely on global reset.
- One UI and one API case create invoices as required assessment evidence.
- Generated customer accounts and invoices may remain because customer-level deletion is unavailable.
- The public `/refresh` endpoint must never be called; it resets shared application data.

## Stability rules

- Do not assert exact catalog counts, prices, product IDs, cart IDs, or invoice numbers.
- Assert schema/business invariants: non-empty names, valid IDs, expected status, and current cart contents.
- Keep state-changing tests serial.
- Retry only bounded, understood boundaries such as catalog loading or an invoice request that visibly left the user on the payment step.
