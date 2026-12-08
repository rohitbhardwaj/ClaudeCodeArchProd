# Blast Radius Guide

## Why This Kata Matters

Regional tax exemptions sound like one tax rule, but tax behavior touches checkout totals, invoices, refunds, compliance reports, APIs, logs, tests, and rollback.

## Good Blast-Radius Thinking

A strong architect asks:

```text
Where is the source tax rule?
Where is total price calculated?
Where is tax exposed to clients?
Where are invoices generated?
Where are refunds calculated?
Where are tax reports exported?
Which entry points use checkout?
Which tests protect this behavior?
What logging is safe?
How can we disable the change?
Who owns each area?
```

## Weak Blast-Radius Thinking

Weak answer:

```text
Only update TaxPolicy and one test.
```

Why weak:

```text
Tax affects money, compliance, invoice, refund, reporting, and multiple entry points.
```
