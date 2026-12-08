# CLAUDE.md

## Refactor Rule

A refactor must preserve behavior.

## Required Behavior to Preserve

```text
Expired coupons are rejected.
Enterprise-only coupons require enterprise customers.
Null coupons are handled safely.
Reason codes are preserved.
Edge-case tests are preserved.
```

## Never

```text
Do not change behavior in refactor-only PRs.
Do not remove edge-case tests.
Do not change reason codes without approval.
Do not weaken eligibility checks.
```
