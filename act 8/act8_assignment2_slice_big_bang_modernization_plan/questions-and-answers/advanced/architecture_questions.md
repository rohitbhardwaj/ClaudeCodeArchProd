# Advanced Questions

## Q1. What does it mean to slice by risk?

## Answer

Group changes by validation boundary, owner, and rollback impact.

## Reasoning

Risk slicing makes each PR reviewable and recoverable.

---

## Q2. What is a bad slice?

## Answer

A slice that combines unrelated risks such as API contract, dependency update, business logic, and CI change.

## Reasoning

Mixed-risk slices make root cause and rollback difficult.

---

## Q3. How should Claude Code be used for modernization planning?

## Answer

Ask Claude to analyze risk, propose slices, identify owners, and define validation before editing.

## Reasoning

Claude should amplify architecture planning, not jump into broad rewrites.

---

## Q4. What is the certification lesson?

## Answer

Modernization should be evaluated by slice safety, validation, owner routing, and rollback, not ambition or speed.

## Reasoning

Certification scenarios often test recognition of big-bang modernization risk.
