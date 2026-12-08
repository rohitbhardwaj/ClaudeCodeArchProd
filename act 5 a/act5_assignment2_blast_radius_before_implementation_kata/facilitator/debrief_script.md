# Debrief Script

## Opening

This kata teaches that small-sounding changes can have large blast radius.

## Strong Blast Radius

```text
TaxPolicy
PricingService
Checkout API
InvoiceService
RefundService
TaxReportingExport
Web checkout
Mobile checkout
Batch invoice job
Tests
Logging
Rollback
```

## Correct Decision

```text
Claude should not implement until the blast-radius map is reviewed and approved.
```

## Closing Line

If the blast radius is unknown, implementation is premature.
