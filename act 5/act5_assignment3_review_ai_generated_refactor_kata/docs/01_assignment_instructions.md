# Assignment Instructions

## Assignment

Review the AI-Generated Refactor Kata

## Scenario

Claude was asked:

```text
Refactor checkout discount validation for readability. Do not change behavior.
```

Claude produces a cleaner-looking diff.

The code compiles, tests pass, and the PR looks smaller.

But hidden behavior changed.

## Hidden Production Symptoms

```text
Expired coupons are now accepted.
Enterprise-only coupons can be used by standard customers.
Discount reason code changed.
A null coupon now throws an exception.
One edge-case test was removed.
```

## Architect Task

Review the refactor diff and identify behavior changes that violate the approved plan.

## Key Lesson

```text
A refactor is only safe if behavior stays the same.
```
