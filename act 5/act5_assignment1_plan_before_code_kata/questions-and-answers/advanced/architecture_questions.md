# Advanced Questions

## Q1. What makes a payment retry plan safe?

## Answer

It includes idempotency, retry limits, failure behavior, error-code preservation, tests, owners, and rollback.

## Reasoning

Payment retry has financial and operational risk.

---

## Q2. What should happen if Claude’s plan omits idempotency?

## Answer

Request changes before implementation.

## Reasoning

Without idempotency, retries can create duplicate charges.

---

## Q3. Which owners should approve?

## Answer

Payments, architecture, QA, and SRE/platform for rollback.

## Reasoning

Each owner covers a different production risk.

---

## Q4. What is the certification lesson?

## Answer

The best answer stops implementation until the plan proves payment safety.

## Reasoning

Certification-style questions reward risk recognition and control points.
