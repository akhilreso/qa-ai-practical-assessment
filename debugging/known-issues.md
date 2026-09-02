# Known Issues — Toolshop

| ID | Issue | Mitigation | Status |
|----|-------|------------|--------|
| KI-001 | Shared demo customer may be changed or locked | Credentials can be overridden through `.env`; UI uses unique users | External risk |
| KI-002 | Invoice API requires `billing_country: "TG"` | `InvoiceApiClient.ASSESSMENT_INVOICE_BILLING` | Fixed |
| KI-003 | Postcode lookup can clear house number and keep checkout disabled | Wait for lookup, restore value, assert enabled state | Mitigated |
| KI-004 | Logout behind user menu dropdown | `HeaderComponent.clickLogout()` | Fixed |
| KI-005 | Registration intermittently returns HTTP 500 | Keep API auth deterministic; serialize state-changing UI tests | External risk |

Evidence: [`../evidence/reports/index.html`](../evidence/reports/index.html)
