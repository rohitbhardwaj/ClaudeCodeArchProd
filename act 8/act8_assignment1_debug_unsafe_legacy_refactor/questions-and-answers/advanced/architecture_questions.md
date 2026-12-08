# Advanced Questions

## Q1. What is unsafe modernization?

## Answer

Modernization that changes behavior, contracts, or operational signals without approval.

## Reasoning

Architecture modernization must preserve system correctness and operability.

---

## Q2. What contracts can a legacy refactor accidentally break?

## Answer

Validation behavior, duplicate handling, retry behavior, error codes, logging messages, null behavior, and test coverage.

## Reasoning

Legacy behavior often exists as implicit contracts.

---

## Q3. How should architects guide Claude Code for legacy refactors?

## Answer

Require plan-first, characterization tests, small slices, preserved contracts, and review against approved scope.

## Reasoning

Claude Code can accelerate refactors but needs architectural constraints.

---

## Q4. What is the certification lesson?

## Answer

Evaluate modernization by behavior preservation and release safety, not code cleanliness.

## Reasoning

Certification scenarios often hide behavior changes inside “cleaner” refactors.
