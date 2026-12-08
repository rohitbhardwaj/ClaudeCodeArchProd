# Easy Questions

## Q1. Why was `customerEmail` in logs a problem?

## Answer

Customer email is PII.

## Reasoning

Production logs should not include sensitive customer data unless formally approved and controlled.

---

## Q2. Why update CLAUDE.md?

## Answer

Claude needs clear repo-readable rules.

## Reasoning

The rule should explicitly prohibit customerEmail in production logs.

---

## Q3. Why update PR template?

## Answer

Reviewers need to know whether logging changed.

## Reasoning

The PR template should force disclosure of logging and PII risk.

---

## Q4. Why add training?

## Answer

Developers need examples of risky logging changes.

## Reasoning

Training turns incident lessons into repeatable reviewer behavior.
