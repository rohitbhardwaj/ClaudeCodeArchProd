# Tax Architecture Boundaries

## TaxPolicy

Source of tax rule.

## PricingService

Calculates customer-facing checkout total.

## InvoiceService

Generates invoice total that must match checkout.

## RefundService

Reverses tax correctly.

## TaxReportingExport

Supports finance/compliance reporting.
