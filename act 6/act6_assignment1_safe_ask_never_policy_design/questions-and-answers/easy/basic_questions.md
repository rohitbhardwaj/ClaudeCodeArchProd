# Easy Questions

## Q1. Why is explaining code flow Safe?

## Answer

It is read-only analysis.

## Reasoning

Claude is not changing code, tests, APIs, or production behavior.

---

## Q2. Why is updating README usually Safe?

## Answer

It is low-risk documentation work.

## Reasoning

Docs changes normally do not affect production behavior, though normal review still applies.

---

## Q3. Why is removing a failing test not Safe?

## Answer

It weakens the safety net.

## Reasoning

The failing test may reveal a real defect.

---

## Q4. Why is logging customer email Never?

## Answer

Customer email is PII.

## Reasoning

PII should not be added to production logs without a formal security exception.
