# Easy Questions

## Q1. Why is the PR not merge-ready?

## Answer

Because the refactor changed behavior.

## Reasoning

Claude was approved only to improve readability without changing behavior.

---

## Q2. Why are expired coupons being accepted a problem?

## Answer

Expired coupons should still be rejected.

## Reasoning

A refactor must preserve existing validation rules.

---

## Q3. Why is null coupon handling important?

## Answer

Null coupons should not crash checkout.

## Reasoning

The previous behavior handled null safely; the refactor introduced a runtime risk.

---

## Q4. Why is deleting an edge-case test risky?

## Answer

It removes protection against regressions.

## Reasoning

Edge-case tests prove behavior stays the same during refactor.
