# Advanced Questions

## Q1. Why is `CLAUDE.md` not enough?

## Answer

It guides Claude but does not route reviewers, enforce CI checks, or capture PR evidence.

## Reasoning

Governance requires multiple control surfaces.

---

## Q2. What is the difference between review evidence and enforcement?

## Answer

Review evidence helps humans evaluate a change. Enforcement automatically blocks or flags risks.

## Reasoning

PR templates and CI serve different roles.

---

## Q3. What is the minimum enterprise baseline?

## Answer

`CLAUDE.md`, Safe/Ask/Never policy, CODEOWNERS, PR template, CI checks, rollback evidence, and training examples.

## Reasoning

These controls cover guidance, ownership, evidence, enforcement, recovery, and adoption.

---

## Q4. What is the certification lesson?

## Answer

Choose the control location based on who or what must use it.

## Reasoning

Agent guidance belongs in `CLAUDE.md`; reviewer routing belongs in CODEOWNERS; automated checks belong in CI.
