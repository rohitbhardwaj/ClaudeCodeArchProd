# Easy Questions

## Q1. Why is the PR not merge-ready?

## Answer

Because the refactor changed production behavior.

## Reasoning

The task was to improve maintainability, not change validation, retry, logging, or tests.

---

## Q2. Why are characterization tests important?

## Answer

They capture existing behavior before refactor.

## Reasoning

They help detect accidental behavior changes during modernization.

---

## Q3. Why is removing duplicate-order tests risky?

## Answer

It weakens protection against duplicate order processing.

## Reasoning

Legacy systems often rely on tests to document critical behavior.

---

## Q4. Why should error codes be preserved?

## Answer

Support dashboards and clients may depend on them.

## Reasoning

Changing support-facing error codes can break operations.
