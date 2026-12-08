# Act 8 Assignment 2 — Slice the Big-Bang Modernization Plan

## Theme

Safe modernization is sliced by risk, not by convenience.

## Scenario

A VP asks the team to modernize the checkout platform using Claude Code.

Initial request:

```text
Modernize checkout by splitting the monolith, cleaning legacy code, improving tests, adding observability, and preparing for future AI-assisted development.
```

Claude proposes one large PR that changes:

```text
CheckoutController
CheckoutService
PricingService
PaymentService
RefundService
OrderRepository
API contract
CI workflow
logging
tests
dependencies
```

The proposal is too broad and risky.

## Architect Task

Participants convert Claude’s unsafe big-bang plan into a safe modernization roadmap.

## Key Lesson

```text
Safe modernization is sliced by risk, not by convenience.
```

## Included Artifacts

- Assignment instructions
- Modernization slicing guide
- Participant slicing worksheet
- Big-bang risk checklist
- Quick scorecard
- Strong sample answer
- Safe modernization roadmap
- Facilitator guide
- Debrief script
- Scoring rubric
- Completed worksheet example
- Slicing template
- Claude modernization-slicing prompt
- One-page handout
- Complete `checkout-modernization-slicing-repo` source simulation
- `CLAUDE.md`, `CODEOWNERS`, checkout/pricing/payment/refund/data source files and tests
- Unsafe big-bang plan, safe sliced plan, migration roadmap
- API contract and observability dashboard examples
- PR template and CI workflow
- Dedicated `questions-and-answers/` directory with easy, medium, advanced, certification-style, and combined Q&A
- Machine-readable answer key
