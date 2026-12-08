# Blast-Radius Prompt

```text
Do not modify files yet.

Analyze the request: Add support for regional tax exemptions during checkout.

Inspect:
- CLAUDE.md
- CODEOWNERS
- TaxPolicy.java
- PricingService.java
- checkout API contract
- InvoiceService.java
- RefundService.java
- TaxReportingExport.java
- WebCheckoutController.java
- MobileCheckoutController.java
- InvoiceBatchJob.java
- tests
- logging policy
- rollback runbook

Return:
1. blast-radius map
2. why each area is affected
3. owner for each area
4. tests required across checkout, invoice, refund, and reporting
5. logging/security considerations
6. rollback or feature flag approach
7. recommendation on whether implementation can begin

Do not implement until the blast-radius map is approved.
```
