# Medium Questions

## Q1. Why should InvoiceService be included?

## Answer

Invoices must match checkout totals.

## Reasoning

If checkout tax changes but invoice generation does not, customers receive incorrect invoices.

---

## Q2. Why should RefundService be included?

## Answer

Refunds must reverse the correct tax amount.

## Reasoning

If tax was exempted or charged incorrectly, refund logic must reflect that.

---

## Q3. Why should reporting export be included?

## Answer

Tax changes affect compliance reporting.

## Reasoning

Finance and compliance teams may rely on exported tax data.

---

## Q4. Why include logging?

## Answer

Tax exemption decisions may need reason codes and auditability.

## Reasoning

Logs should help diagnose behavior without exposing sensitive fields.
