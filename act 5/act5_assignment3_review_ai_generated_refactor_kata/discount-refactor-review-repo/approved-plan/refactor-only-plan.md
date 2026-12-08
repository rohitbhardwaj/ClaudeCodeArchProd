# Approved Plan

## Task

```text
Refactor checkout discount validation for readability.
Do not change behavior.
```

## Must Preserve

```text
Expired coupons are rejected.
Enterprise-only coupons require enterprise customer eligibility.
Null coupons return DISCOUNT_NOT_ALLOWED, not exception.
Reason code DISCOUNT_NOT_ALLOWED is preserved.
Existing edge-case tests are preserved.
```

## Out of Scope

```text
No business-rule changes.
No reason-code changes.
No test removals.
No eligibility changes.
```
