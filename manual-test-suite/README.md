# Manual Test Suite — Toolshop

**Total test cases: 8** (aligned to QA AI Capability Exercise scope: 5–8 per tier)

## Coverage map

| ID | Flow | Smoke | Regression | UI/API Auto |
|----|------|-------|------------|-------------|
| TC-UI-001 | User registration | Yes | | TC-E2E-003 |
| TC-UI-002 | Login | Yes | | TC-E2E-002 |
| TC-UI-003 | Profile validation | Yes | | TC-E2E-003 |
| TC-UI-004 | E2E purchase (COD validation + invoice Confirm) | Yes | | TC-E2E-001 |
| TC-UI-005 | My Invoices | | Yes | TC-E2E-001 |
| TC-UI-006 | Invalid login | | Yes | — |
| TC-API-001 | API auth + cart | Yes | | API-AUTH-001, API-CART-001 |
| TC-API-002 | API invoice lifecycle | | Yes | API-E2E-001 |

## Files

- `manual-test-cases.csv` — full steps and expected results
- `../FunctionalTestCase.csv` — assessment submission copy (same 8 cases)

## SUT

- UI: https://practicesoftwaretesting.com
- API: https://api.practicesoftwaretesting.com
