# Requirement Traceability Matrix (RTM) — Toolshop

| Req ID | Requirement | Manual TC | UI Auto | API Auto | Status |
|--------|-------------|-----------|---------|----------|--------|
| AC1-UI | Register, login, profile | TC-UI-001–003 | TC-E2E-002, TC-E2E-003 | — | Covered |
| AC2-UI | E2E purchase COD + two distinct completion actions + invoice | TC-UI-004–005 | TC-E2E-001, TC-E2E-005 | — | Covered |
| AC1-API | Login, bearer token, current user, cart | TC-API-001 | — | API-AUTH-001, API-AUTH-002, API-CART-001 | Covered |
| AC2-API | Product, cart, invoice | TC-API-002 | — | API-E2E-001 | Covered |
| NEG | Invalid login remains unauthenticated | TC-UI-006 | TC-E2E-006 | API-AUTH-003 | Covered |
| DATA | Runtime product and isolated cart data | TC-API-001–002 | TC-E2E-001, TC-E2E-004–005 | API-PROD-001, API-CART-001–002 | Covered |

**Invoice rule:** `TC-E2E-001` validates payment with **Finish**, then uses **Confirm** to create and display the invoice. A retry of Confirm is allowed only when the first invoice request leaves the UI on the payment step.

**Coverage:** Key acceptance criteria trace to 8 manual / 6 UI / 8 API cases.
