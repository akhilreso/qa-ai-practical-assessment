# Debugging Log

## 2026-09-02

### Runtime incompatibility

- **Observed:** Installed Playwright required Node.js 20+, while the default terminal runtime was Node.js 18.
- **Evidence:** Playwright refused to launch and printed its minimum runtime requirement.
- **Action:** Final verification used Node.js 22. README prerequisites remain Node.js 20+.

### Catalog skeleton timed out

- **Observed:** Home page loaded navigation and product skeletons, but product links did not become visible.
- **Cause:** Live catalog data was intermittently delayed; navigation success alone did not prove catalog readiness.
- **Action:** `HomePage.navigateToHome` retries the complete navigation-plus-catalog boundary with a bounded timeout.
- **Review:** Assertions are not retried or bypassed.

### Checkout remained disabled

- **Observed:** Billing fields appeared filled, but `proceed-3` remained disabled; screenshots showed house number was later cleared.
- **Cause:** Netherlands postcode lookup asynchronously replaced fields after automation initially filled them.
- **Action:** Wait for lookup activity, restore the required house number when needed, then assert postal/house values and enabled state.
- **Review:** No force-click on the disabled button.

### Invoice confirmation remained on payment

- **Observed:** Payment validation succeeded and Confirm remained visible, but no order confirmation appeared.
- **Cause:** Live invoice creation occasionally did not complete after the first Confirm request.
- **Action:** Click Confirm once; only if confirmation is absent and Confirm is still visible, retry once and require the success UI.
- **Review:** The two required business actions remain explicit: Finish validates payment, Confirm creates the invoice.

### API registration instability

- **Observed:** `/users/register` intermittently returned HTTP 500 or exceeded 30 seconds; unrelated product/cart/payment calls passed.
- **Cause:** Shared external registration endpoint instability.
- **Action:** Keep registration in UI/manual scope. API authentication validates the documented login contract with an environment-overridable demo customer.
- **Review:** No status-code relaxation, mock, or shared `/refresh` reset was introduced.

### Final result

- UI: 6/6 passed.
- API: 8/8 passed.
- TypeScript: passed.
