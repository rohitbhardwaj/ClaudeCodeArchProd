# Assignment Instructions

## Assignment

Blast Radius Before Implementation Kata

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

Create a blast-radius map before Claude is allowed to implement.

## Key Lesson

```text
Before Claude changes code, architects must understand what the change can break.
```
