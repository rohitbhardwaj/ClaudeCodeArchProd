# Easy Questions

## Q1. Why should a PR disclose Claude usage?

## Answer

So reviewers know the change was AI-assisted.

## Reasoning

Reviewers need context about how the change was produced and what instructions guided it.

---

## Q2. Why include the Claude prompt/task summary?

## Answer

So reviewers can judge whether Claude was asked the right thing.

## Reasoning

A bad prompt can create risky code even if the diff looks clean.

---

## Q3. Why list files changed by Claude?

## Answer

So reviewers can focus on AI-touched scope.

## Reasoning

It helps reviewers understand blast radius and human follow-up edits.

---

## Q4. Why is rollback needed?

## Answer

Production changes can fail.

## Reasoning

A rollback plan explains how to recover safely.
