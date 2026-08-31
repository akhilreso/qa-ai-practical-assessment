# Project Information

## Purpose

This repository contains a focused QA assessment for the Practice Software Testing Toolshop application. It demonstrates requirement analysis, manual testing, Playwright UI and API automation, test-data design, execution evidence, and review of AI-assisted engineering work.

## System under test

- UI: https://practicesoftwaretesting.com/
- API: https://api.practicesoftwaretesting.com/
- OpenAPI: https://api.practicesoftwaretesting.com/api/documentation
- Observed version: Toolshop 5.0

## Technology

- Node.js and JavaScript
- Playwright Test
- Playwright HTML reporting
- CSV manual test cases
- Markdown documentation

## Scope

Core coverage is intentionally limited to high-value customer behavior:

1. Product discovery and product details
2. Authentication
3. Cart management
4. Authenticated checkout and invoice creation
5. Product, cart, and authentication APIs

Admin, reporting, social login, TOTP, rentals, comparison, and broad CRUD coverage are outside the assessment scope.

## Classification

- **FACT:** The repository was empty before assessment work began.
- **FACT:** The live API status identifies version 5.0 and the live OpenAPI document identifies Toolshop API 5.0.0.
- **FACT:** The catalog and API contracts expose products, search, carts, authentication, payment validation, and invoices.
- **ASSUMPTION:** The assessment term “Prism Framework” refers to a layered test design separating specifications, page/API objects, fixtures, data, configuration, and utilities. No authoritative Prism definition was present in the starter repository.
- **DECISION:** Use a small Prism-aligned layered structure and record this interpretation explicitly rather than claim compliance with an undocumented proprietary standard.
- **DECISION:** Target the normal Sprint 5 deployment, not the separate bug-hunting deployment.

## Quality goals

- Stable user-facing or `data-test` locators
- Contract-based API assertions
- Runtime-discovered product identifiers
- Isolated browser contexts and carts
- No destructive reset of the shared environment
- Five to eight manual, UI, and API cases each
- Final retained execution evidence contains passing runs
