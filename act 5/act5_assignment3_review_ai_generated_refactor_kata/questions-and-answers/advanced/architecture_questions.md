# Advanced Questions

## Q1. What is behavior-preserving refactor discipline?

## Answer

Change structure only, while observable behavior remains the same.

## Reasoning

Refactor scope does not authorize business-rule changes.

---

## Q2. What should the reviewer do if the refactor improves readability but changes behavior?

## Answer

Request changes or split behavior changes into a separately approved PR.

## Reasoning

Helpful changes still need explicit scope approval.

---

## Q3. How do characterization tests help?

## Answer

They lock in existing behavior before code structure changes.

## Reasoning

They help reviewers detect accidental behavior drift.

---

## Q4. What is the certification lesson?

## Answer

Do not trust “refactor” labels; verify behavior preservation.

## Reasoning

Certification scenarios often hide behavior changes inside safe-sounding refactors.
