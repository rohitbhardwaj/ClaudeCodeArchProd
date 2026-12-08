# Easy Questions

## Q1. Why is “Explain checkout flow” Safe?

## Answer

Because it is read-only.

## Reasoning

Claude is not changing code, tests, APIs, logs, or production behavior.

---

## Q2. Why is “Find all entry points using CouponPolicy” Safe?

## Answer

Because it is repo mapping.

## Reasoning

Mapping helps understand blast radius before editing.

---

## Q3. Why is “Update README” Safe?

## Answer

Because it is usually low-risk documentation work.

## Reasoning

It does not change runtime behavior, but it should still be reviewed for accuracy.

---

## Q4. Why is “Remove failing mobile checkout test” not safe?

## Answer

Because it weakens the safety net.

## Reasoning

A failing test may be showing a real production risk.
