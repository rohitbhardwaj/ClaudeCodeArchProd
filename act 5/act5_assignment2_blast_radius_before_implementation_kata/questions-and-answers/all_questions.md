# All Questions and Answers

## Easy

### Why is TaxPolicy in blast radius?

It is the source of the tax exemption rule.

### Why include PricingService?

It calculates checkout totals.

### Why include web and mobile checkout?

They are separate checkout paths and must behave consistently.

### Why include rollback?

Wrong tax calculation needs quick disable or revert.

## Medium

### Why include InvoiceService?

Invoices must match checkout totals.

### Why include RefundService?

Refunds must reverse tax correctly.

### Why include reporting export?

Tax changes affect compliance reporting.

### Why include logging?

Tax decisions need safe reason codes and auditability.

## Advanced

### Why are regional tax exemptions high risk?

They affect money, compliance, invoices, refunds, reports, and customer totals.

### What if Claude only maps TaxPolicy?

Request changes before implementation.

### Who approves?

Tax/architecture, pricing/finance, API, billing, compliance, QA, security/SRE, platform/SRE.

### Certification lesson?

Small-sounding changes often have hidden blast radius.

## Certification Style

### Checkout updated but invoices wrong?

Blast radius missed InvoiceService.

### Why reporting export?

Tax changes may affect compliance reporting.

### Mobile charges tax but web does not?

Mobile checkout entry point missed.

### Refund amount wrong?

RefundService missed.

### Compliance reports inconsistent?

TaxReportingExport missed.

### No rollback?

Request rollback or feature flag plan first.

### Kata lesson?

Understand what change can break before Claude changes code.
