# Medium Questions

## Q1. Why is adding enterprise-only coupon support Ask First?

## Answer

It changes business behavior.

## Reasoning

It affects who can use coupons, how checkout behaves, and possibly pricing, API responses, tests, and support workflows.

---

## Q2. Why is changing API response Ask First?

## Answer

It changes a public contract.

## Reasoning

Clients may depend on the current response structure. API owner review and contract tests are needed.

---

## Q3. Why is adding a dependency Ask First?

## Answer

Dependencies introduce supply-chain and license risk.

## Reasoning

A dependency can bring vulnerabilities, transitive packages, version conflicts, and operational risk.

---

## Q4. Why is rewriting tests Ask First?

## Answer

Because test rewrites can hide behavior changes.

## Reasoning

Tests are not just code. They are evidence of expected behavior.
