# Review and Reflection

## What AI assisted with

Cursor helped inspect the repository and live contracts, structure the scope, generate initial page/API abstractions, map requirements, diagnose Playwright traces/screenshots, and update documentation.

## Human review applied

- Compared suggested endpoints with the live OpenAPI document.
- Inspected live `data-test` selectors instead of relying on assumed CSS.
- Rejected generic performance/security requirements that were not supplied by Toolshop or the assessment.
- Verified the two-action checkout behavior against the live UI.
- Ran TypeScript, six UI tests, and eight API tests rather than claiming code-only completion.
- Replaced unstable API registration with the documented login contract while retaining registration coverage in UI/manual scope.

## Corrections made after execution

1. Added missing negative UI authentication coverage (`TC-E2E-006`).
2. Retried catalog readiness as one bounded navigation boundary.
3. Corrected async postcode handling without force-clicking disabled checkout controls.
4. Separated payment validation from invoice confirmation.
5. Limited invoice confirmation retry to a visible, incomplete payment state.
6. Updated RTM, counts, prompt logs, and HTML evidence to match the actual implementation.

## Limitations

- The SUT is a shared external environment, so network and data availability remain outside framework control.
- Chromium is the only evidence browser.
- Registration and invoice records created during required tests cannot be cleaned up with customer permissions.
- “Prism Framework” was not defined by a supplied rubric; the implementation uses a conventional layered Playwright structure and does not claim proprietary Prism conformance.

## Outcome

The repository now provides aligned planning, eight manual cases, six UI cases, eight API cases, prompt history, traceability, test-data strategy, debugging evidence, and clean Playwright HTML reports. The strongest improvement over the initial review is that documentation claims are backed by runnable Toolshop code and observed passing execution.
