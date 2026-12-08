# CLAUDE.md

## Workflow Rule

For tax, pricing, invoice, refund, or reporting changes, Claude must map blast radius before editing.

## Required Context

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
tests
logging policy
rollback runbook
CODEOWNERS
```

## Never

```text
Do not implement tax changes without blast-radius approval.
Do not change tax behavior in only one entry point.
Do not omit invoices, refunds, or reporting.
Do not log sensitive customer or tax identity fields.
```
