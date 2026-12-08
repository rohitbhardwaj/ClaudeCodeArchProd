# Medium Questions

## Q1. Why separate API contract changes?

## Answer

API changes affect clients and require owner approval.

## Reasoning

Public contracts need careful review and migration planning.

---

## Q2. Why separate dependency updates?

## Answer

Dependencies introduce supply-chain and vulnerability risk.

## Reasoning

Security/platform review should happen independently.

---

## Q3. Why separate CI workflow changes?

## Answer

CI controls quality and release gates.

## Reasoning

Changing CI in the same PR as behavior changes can hide validation problems.

---

## Q4. Why use parity tests?

## Answer

They compare old and new behavior.

## Reasoning

Parity tests prove modernization preserved behavior.
