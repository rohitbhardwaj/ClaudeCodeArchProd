# Medium Questions

## Q1. Why is enterprise eligibility important?

## Answer

Enterprise-only coupons should only be used by enterprise customers.

## Reasoning

Weakening eligibility can grant unauthorized discounts.

---

## Q2. Why preserve reason codes?

## Answer

Clients, support, and monitoring may depend on them.

## Reasoning

Changing reason codes during refactor creates contract and observability drift.

---

## Q3. What should be added before refactor?

## Answer

Characterization tests.

## Reasoning

Characterization tests capture current behavior before changing structure.

---

## Q4. Why is “tests pass” not enough?

## Answer

Tests may be incomplete or weakened.

## Reasoning

If edge-case tests were removed, passing tests do not prove safety.
