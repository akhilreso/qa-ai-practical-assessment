# Prompt History

Documentation of AI-assisted development for the **Toolshop QA AI Capability Exercise**.

**Primary AI tool:** Cursor (Agent mode)  
**Detailed iteration logs:** [`ai-prompts/`](ai-prompts/) (assessment deliverable)

---

## Phase 1 — Bootstrap (Aug 2026)

| # | Prompt summary | Outcome |
|---|----------------|---------|
| 1 | Enterprise QA repo generator (Playwright, POM, CI, docs) | Initial scaffold (later retargeted) |
| 2 | Requirements, NFR, risk matrix, test strategy | `requirements-and-planning.md` |

---

## Phase 2 — Assessment alignment

| # | Prompt summary | Outcome | Iteration |
|---|----------------|---------|-----------|
| 3 | Clarify scope: 5–8 tests per tier, Toolshop SUT | Trimmed 268 manual → **8** cases | Rejected volume-first approach |
| 4 | Retarget DemoBlaze/FakeStore → Toolshop URLs | Config, POM, clients updated | Fixed wrong SUT (review gap) |
| 5 | Manual cases: COD, double invoice, API `TG` | `FunctionalTestCase.csv` | Added missing business rules |

---

## Phase 3 — Automation & debugging

| # | Prompt summary | Outcome | Iteration |
|---|----------------|---------|-----------|
| 6 | 6 UI E2E: purchase, logout, session, cart, payment, invalid login | `purchase-flow.spec.ts` | Fixed logout menu, invoice text, negative coverage |
| 7 | 8 API lifecycle in one spec | `toolshop-lifecycle.spec.ts` | Deleted 42-test split layout |
| 8 | Invoice API returns 422 | `ASSESSMENT_INVOICE_BILLING` with `TG` | **Prompt → fail → fix → 8/8 pass** |
| 9 | Registration endpoint intermittently returns 500 | Unique UI users; API uses documented customer with `.env` override | Reduced account pollution and API flakiness |
| 10 | Billing Proceed remains disabled | Wait for postcode lookup and restore house number | Preserved real enabled-state validation |
| 11 | Invoice remains on payment step | Bounded Confirm retry only in incomplete state | Final invoice flow passed |

---

## Phase 4 — Tagging, docs, evidence (D–F)

| # | Prompt summary | Outcome |
|---|----------------|---------|
| 12 | `@smoke` / `@regression` + npm scripts | `test:smoke`, `test:regression` |
| 13 | Rewrite `project-info.md` Part A AI workflow | 10-section workflow |
| 14 | Create `ai-prompts/` folder | 5 phase files with prompt/outcome chains |
| 15 | Run suites + retain evidence | Playwright UI/API HTML reports and execution summary |

---

## Validation evidence (2026-09-02)

| Suite | Result |
|-------|--------|
| Full UI | **6/6 PASS** |
| Full API | **8/8 PASS** |

---

## Where to find prompts

| Phase | File |
|-------|------|
| Requirements | `ai-prompts/requirements-and-planning.md` |
| Test design | `ai-prompts/test-design.md` |
| Test data | `ai-prompts/test-data.md` |
| Automation & debug | `ai-prompts/automation-and-debugging.md` |
| Documentation | `ai-prompts/documentation-and-summary.md` |

---

## Lessons from iterations

1. **Validate SUT early** — wrong app invalidates entire suite.
2. **Read assessment payload examples** — invoice `TG` vs full country name.
3. **Capture fix chains in ai-prompts** — reviewers look for prompt → fail → fix evidence.
4. **Commit execution proof** — JSON + report snapshots, not docs-only claims.
