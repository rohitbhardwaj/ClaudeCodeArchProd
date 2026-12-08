# Debrief Script

## Opening

This kata shows that refactors are not automatically safe.

## What Went Wrong

```text
Expired coupons are accepted.
Enterprise-only coupons can be used by standard customers.
Null coupon handling regressed.
Reason code changed.
Edge-case test was removed.
The PR changed behavior even though the plan was refactor-only.
```

## Correct Decision

```text
The PR is not merge-ready.
```

## Required Changes

```text
Restore expired coupon rejection.
Restore enterprise-only eligibility check.
Restore null-safe behavior.
Restore original reason code.
Restore deleted edge-case test.
Add characterization tests.
Confirm behavior-preserving refactor.
```

## Closing Line

A refactor is only safe if behavior stays the same.
