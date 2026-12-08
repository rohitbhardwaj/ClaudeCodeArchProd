# Medium Questions

## Q1. Why is changing refund behavior outside scope?

## Answer

The approved plan explicitly said not to change refund behavior.

## Reasoning

Refund behavior affects money and requires separate owner review.

---

## Q2. Why is customer email in logs a concern?

## Answer

Customer email is sensitive personal data.

## Reasoning

Production logs should avoid PII unless explicitly approved and controlled.

---

## Q3. Why does API contract change need a migration note?

## Answer

Clients may depend on existing enum values or response behavior.

## Reasoning

A migration or compatibility note helps clients and reviewers understand impact.

---

## Q4. Why rerun owner reviews after scope drift?

## Answer

The original approval may not cover the extra changes.

## Reasoning

Refund, logging, API, and test changes require different owners.
