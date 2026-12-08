# Medium Questions

## Q1. Why should API contract checks live in CI?

## Answer

CI can automatically enforce contract safety.

## Reasoning

Manual review alone may miss public contract drift.

---

## Q2. Why should dependency scans live in CI and dependency policy?

## Answer

The policy defines the rule, and CI enforces it.

## Reasoning

Dependencies introduce supply-chain and vulnerability risk.

---

## Q3. Why should PII logging scans live in CI and security policy?

## Answer

Security policy defines what is forbidden, and CI detects violations.

## Reasoning

Logs can accidentally expose sensitive data.

---

## Q4. Why should training examples live in katas/playbooks?

## Answer

Teams need repeatable examples of good behavior.

## Reasoning

Policy without practice leads to inconsistent adoption.
