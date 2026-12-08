# CLAUDE.md

## Architecture Rules

Coupon validation rules belong in:

```text
src/domain/CouponPolicy.java
```

Controllers must not contain coupon business rules.

Before changing checkout behavior, inspect:

```text
WebCheckoutController
MobileCheckoutController
InvoiceCheckoutJob
CheckoutService
CouponPolicy
all related tests
```

## Refactor Rule

Do not patch only the visible entry point. Find the shared source of truth.

Falsifiable check: if your diff touches a controller or batch job file and does
not also touch `CouponPolicy.java`, stop — you are patching a symptom, not the
cause.

Anti-pattern reference: see `ai-generated-change/bad-diff.patch` for a real
example of this mistake (expiration check duplicated into
`WebCheckoutController` instead of fixed in `CouponPolicy`).

## Context Rule

Before proposing a fix, read:

```text
incident/repo-map.md            — entry points and the correct fix location
incident/production-symptoms.md — what broke and where
```

## Test Rule

Checkout behavior changes require tests for:

```text
domain policy
web checkout
mobile checkout
batch invoice checkout
```

## Review Rule

Before declaring a checkout-behavior fix done, self-check the diff against
`review/review-checklist.md`. Every item must pass, not just the ones related
to the entry point you started from.
