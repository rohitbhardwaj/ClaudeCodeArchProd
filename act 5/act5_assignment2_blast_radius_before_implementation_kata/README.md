# Act 5 Assignment 2 — Blast Radius Before Implementation Kata

## Theme

Before Claude changes code, architects must understand what the change can break.

## Scenario

A team asks Claude Code:

```text
Add support for regional tax exemptions during checkout.
```

This sounds small, but it may affect:

```text
TaxPolicy
PricingService
Checkout API response
Invoice generation
RefundService
Reporting export
Web checkout
Mobile checkout
Batch invoice job
Tests
Logging
Rollback
```

## Production Risk

```text
Wrong tax may be charged.
Invoices may not match checkout totals.
Refunds may calculate tax incorrectly.
Regional compliance rules may be violated.
Reporting exports may be inconsistent.
Mobile may miss exemption logic.
Batch invoices may use old tax behavior.
```

## Architect Task

Participants create a blast-radius map before Claude is allowed to implement.

## Key Lesson

```text
Before Claude changes code, architects must understand what the change can break.
```

## Included Artifacts

- Assignment instructions
- Blast-radius kata guide
- Participant worksheet
- Blast-radius checklist
- Strong sample answer
- Expected answer and map
- Facilitator guide
- Debrief script
- Scoring rubric
- Completed worksheet example
- Blast-radius map template
- Claude blast-radius prompt
- One-page handout
- Complete `regional-tax-blast-radius-repo` source simulation
- `CLAUDE.md`, `CODEOWNERS`, source files, API contract, tests, docs, runbook, PR template, CI workflow
- Dedicated certification-style Q&A directory with easy, medium, advanced, and scenario questions
