# AI Prompts — Documentation and Summary

---

## Prompt 1: Rewrite project-info.md (Part A)

**Prompt:**
```
Rewrite project-info.md for Toolshop assessment submission.
Include: tools used, test scope (8 manual / 5 UI / 8 API), smoke vs regression matrix,
UI and API acceptance criteria, positive/negative/edge scenarios,
and Part A AI workflow (10 sections: context, requirements, planning, manual design,
automation design, validation, test data, debugging, what not shared, reuse).
```

**Why:** Deliverable 11 requires documented AI workflow; old file referenced DemoBlaze and 268 manual cases.

**Outcome:** `project-info.md` updated for assessment.

---

## Prompt 2: Execution evidence

**Prompt:**
```
Run npm run test:smoke and npm run test:regression in automation/.
Capture pass/fail counts, duration, JUnit paths in evidence/execution-summary.json.
Include timestamp and git branch for submission evidence.
```

**Why:** Assessment requires proof of execution, not just code.

**Outcome:** `evidence/execution-summary.json` with smoke/regression results.

---

## Prompt 3: README and RTM alignment

**Prompt:**
```
Update README.md test counts (8 manual, 6 UI, 8 API), SUT URLs (Toolshop),
smoke/regression commands, and planning/requirement-traceability-matrix.md
to map TC-UI/API/E2E IDs to acceptance criteria.
```

**Why:** Reviewers cross-check README, RTM, and actual test files.

**Outcome:** Consistent documentation across planning and root README.

---

## Prompt 4: Phase D–F completion

**Prompt:**
```
Start phase D-F:
- Tag all E2E/API tests @smoke/@regression
- Create ai-prompts/ folder with prompt history by phase
- Run full smoke + regression suites
- Commit evidence and push
```

**Why:** Final assessment phases cover tagging, AI audit trail, execution, and git history.

**Outcome:** `ai-prompts/` folder, tagged specs, execution evidence, commits.

---

## Prompt 5: Address assessor feedback

**Prompt:**
```
Raise the Toolshop assessment above the basic threshold.
Prioritize traceability, explicit two-action invoice behavior, accurate data/environment
strategy, complete prompt evidence, runnable Playwright UI/API tests, and committed HTML reports.
Do not claim results that were not observed.
```

**Outcome:** RTM updated to 8 manual / 6 UI / 8 API; generic planning claims were replaced with observed Toolshop facts; clean Playwright HTML reports were retained for both suites.
