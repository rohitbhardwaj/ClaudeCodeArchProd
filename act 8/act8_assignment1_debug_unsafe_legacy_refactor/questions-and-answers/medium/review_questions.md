# Medium Questions

## Q1. Why is removing a retry wrapper risky?

## Answer

It changes reliability behavior.

## Reasoning

Payment confirmation may depend on retry behavior during transient failures.

---

## Q2. Why is logging format important?

## Answer

Dashboards and alerts may parse specific log messages.

## Reasoning

Changing logs during refactor can create observability blind spots.

---

## Q3. Why split modernization into smaller PRs?

## Answer

Smaller PRs reduce blast radius and simplify review/rollback.

## Reasoning

Big legacy refactors hide behavior changes.

---

## Q4. What should the reviewer do if code is cleaner but behavior changed?

## Answer

Request changes or split behavior changes into separately approved work.

## Reasoning

Clean code does not justify unapproved production behavior changes.
