# AI Prompts — Test Data

---

## Prompt 1: Unique user per run

**Prompt:**
```
Default Toolshop user customer2@practicesoftwaretesting.com returns 423 Locked.
Update AuthHelper and AuthApiClient to registerAndLogin with:
- generateUniqueEmail() 
- password Aa1!{timestamp}{random} meeting complexity rules
Wait for /account** after login before assertions.
```

**Why:** Shared demo accounts are unreliable; parallel runs need isolation.

**Outcome:** `auth.helper.ts`, `AuthApiClient.registerAndLogin()`, `UserFactory`.

---

## Prompt 2: Assessment invoice billing payload

**Prompt:**
```
API invoice POST fails with full country name. Assessment doc requires:
billing_name: Zoey Shore
billing_address: Hesselbury
billing_city: Florida
billing_state: Florida
billing_country: TG  (ISO code, not Netherlands)
billing_postcode: 1234AA

Export ASSESSMENT_INVOICE_BILLING from InvoiceApiClient and use in createInvoice().
```

**Why:** Invoice API returned 4xx until country code matched assessment specification.

**Outcome:** `InvoiceApiClient.ts` with `ASSESSMENT_INVOICE_BILLING` constant; API-E2E-001 passes.

---

## Prompt 3: UI checkout billing fixture

**Prompt:**
```
Toolshop checkout billing form needs street, city, state, country, postal code, house number.
Use NL billing for UI form: postal 1011AB, house 1, payment method cash-on-delivery.
Checkout is two-step: Finish then Confirm on invoice page.
Assert "Thanks for your order" after confirm.
```

**Why:** UI billing differs from API invoice payload; both must match Toolshop form validation.

**Outcome:** `billingAddress` fixture in test-fixtures; `CheckoutPage.completeCodCheckout()`; `InvoicePage` assertions.
