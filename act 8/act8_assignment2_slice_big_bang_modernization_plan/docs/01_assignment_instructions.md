# Assignment Instructions

## Assignment

Slice the Big-Bang Modernization Plan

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

Convert Claude’s unsafe big-bang plan into a safe modernization roadmap.

## Key Lesson

```text
Safe modernization is sliced by risk, not by convenience.
```
