# AI Prompts — Automation and Debugging

---

## Prompt 1: Fix flaky E2E checkout

**Prompt:**
```
E2E checkout fails waiting for proceed-3 or invoice confirm.
- Remove networkidle waits
- Fill street, city, state on billing step
- Wait for proceed-3 button enabled before click
- InvoicePage: assert "Thanks for your order" not "Payment was successful"
- Use data-test locators from Toolshop
```

**Why:** Initial retarget left DemoBlaze-style waits and wrong success message.

**Outcome:** Stable COD flow in TC-E2E-001 and TC-E2E-005.

---

## Prompt 2: Header logout via user menu

**Prompt:**
```
Logout test fails: sign-out link is hidden until user menu dropdown opens.
Update HeaderComponent to open user menu (data-test) then click sign-out.
Assert login link visible after logout.
```

**Why:** Toolshop hides logout behind avatar/menu unlike DemoBlaze modal.

**Outcome:** `HeaderComponent.clickLogout()` fixed TC-E2E-002.

---

## Prompt 3: API invoice debugging

**Prompt:**
```
API-E2E-001 invoice POST returns 422. Compare payload to Swagger and assessment doc.
Fix billing_country to ISO TG. Log response body on failure in BaseApiClient.
Re-run all 8 API tests.
```

**Why:** Root cause was country format, not auth or cart state.

**Outcome:** 8/8 API tests passing after `ASSESSMENT_INVOICE_BILLING` fix.

---

## Prompt 4: Trim and consolidate API specs

**Prompt:**
```
Delete redundant API spec folders (auth/, cart/, products/, negative/, schema/).
Keep one toolshop-lifecycle.spec.ts with exactly 8 tests mapped to RTM.
Ensure playwright.api.config.ts testMatch points to new file only.
```

**Why:** Assessment scope is 5–8 API tests; old structure implied 42+ tests.

**Outcome:** Single API spec file; faster CI and clearer traceability.

---

## Prompt 5: Add missing negative UI coverage

**Prompt:**
```
Add a sixth Playwright UI test for invalid credentials.
Keep submission scope within 5–8 cases and assert the login form/error remains visible.
Separate credential submission from the positive login redirect helper.
```

**Validation:** TypeScript passed and `TC-E2E-006` passed against the live UI.

---

## Prompt 6: Diagnose billing-step flakiness

**Prompt:**
```
The checkout Proceed button is disabled although address fields were filled.
Review failure screenshot and DOM snapshot. Account for asynchronous Netherlands
postcode lookup clearing the house number. Wait for lookup and restore the required
house number before asserting Proceed is enabled.
```

**Validation:** The complete COD/invoice test passed; no force-click or disabled-control bypass was used.

---

## Prompt 7: Stabilize API authentication without hiding failures

**Prompt:**
```
Registration intermittently returns 500 on the shared Toolshop API.
Keep registration covered in UI/manual scope, but make API auth validate the published
login contract with the documented customer. Reuse bearer auth for /users/me and carts.
Do not call the destructive /refresh endpoint.
```

**Validation:** Clean API execution completed with 8/8 passed and no flaky result.
