# One-Page Handout — Blast Radius Before Implementation Kata

## Key Lesson

```text
Before Claude changes code, architects must understand what the change can break.
```

## Tax Exemption Blast Radius

```text
TaxPolicy
PricingService
Checkout API
InvoiceService
RefundService
Reporting export
Web checkout
Mobile checkout
Batch invoice job
Tests
Logging
Rollback
```

## Simple Rule

```text
If a change affects money or compliance, map the blast radius before code.
```
