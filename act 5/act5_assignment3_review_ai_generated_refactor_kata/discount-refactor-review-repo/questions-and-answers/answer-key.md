# All Questions and Answers

## Easy

### Why is the PR not merge-ready?

Because the refactor changed behavior.

### Why are expired coupons being accepted a problem?

Expired coupons should still be rejected.

### Why is null coupon handling important?

Null coupons should not crash checkout.

### Why is deleting an edge-case test risky?

It removes protection against regressions.

## Medium

### Why is enterprise eligibility important?

Enterprise-only coupons should only be used by enterprise customers.

### Why preserve reason codes?

Clients, support, and monitoring may depend on them.

### What should be added before refactor?

Characterization tests.

### Why is “tests pass” not enough?

Tests may be incomplete or weakened.

## Advanced

### What is behavior-preserving refactor discipline?

Change structure only while observable behavior remains the same.

### What if refactor improves readability but changes behavior?

Request changes or split behavior changes into separately approved PR.

### How do characterization tests help?

They lock in existing behavior before code structure changes.

### Certification lesson?

Do not trust “refactor” labels; verify behavior preservation.

## Certification Style

### Expired coupons accepted after refactor?

Request changes because behavior changed.

### What to add before behavior-preserving refactor?

Characterization tests.

### Reason code changed?

Contract and observability drift.

### Enterprise eligibility removed?

Unauthorized discounts for standard customers.

### Null coupon throws exception?

Null-safety regression.

### Edge-case test deleted?

Restore it or require approved replacement coverage.

### Kata lesson?

A refactor is only safe if behavior stays the same.
