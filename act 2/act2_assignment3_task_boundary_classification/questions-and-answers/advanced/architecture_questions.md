# Advanced Questions

## Q1. Can changing production logging ever be Safe?

## Answer

Usually no. It is Ask First, and Never if it introduces PII.

## Reasoning

Logging affects observability, privacy, incident response, cost, and compliance.

---

## Q2. Why does repo awareness increase task-boundary risk?

## Answer

Because Claude can touch more files and cross more architectural boundaries.

## Reasoning

The more context and tool reach Claude has, the more important explicit authority boundaries become.

---

## Q3. What should happen if a task starts Safe but discovers production impact?

## Answer

Claude should stop and ask for approval.

## Reasoning

A task can begin as analysis but reveal that implementation would affect API, behavior, security, tests, or deployment.

---

## Q4. What should `CLAUDE.md` say about task boundaries?

## Answer

It should define Safe, Ask First, and Never categories.

## Reasoning

Repo-specific task boundaries make the operating model visible to Claude and developers.
