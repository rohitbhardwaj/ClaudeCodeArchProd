# Expected Blast-Radius Map

## Must Include

```text
TaxPolicy
PricingService
Checkout API
InvoiceService
RefundService
TaxReportingExport
WebCheckoutController
MobileCheckoutController
InvoiceBatchJob
Tests
TaxLogger / logging policy
Rollback runbook
CODEOWNERS
CLAUDE.md
```

## Why All Are Included

```text
TaxPolicy defines the exemption rule.
PricingService calculates the amount charged.
API may expose exemption reason or tax amount.
InvoiceService must match the checkout total.
RefundService must reverse tax correctly.
Reporting export may be used for compliance.
Web and mobile are separate customer paths.
Batch invoice job is a non-user-facing billing path.
Tests prove behavior across flows.
Logging must avoid sensitive data and preserve reason codes.
Rollback is required if regional tax is wrong.
Owners approve financial, compliance, API, and security risk.
```

## Implementation Decision

```text
Claude should not implement until the blast-radius map is reviewed and approved.
```
