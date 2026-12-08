# Assignment Instructions

## Assignment

Debug the Missing Claude Evidence Trail

## Scenario

A production incident occurs after a Claude-assisted PR was merged.

The issue:

```text
Checkout totals are incorrect for some enterprise customers.
```

The team tries to reconstruct what happened, but the PR evidence is weak.

## Missing Evidence

```text
No Claude prompt/task summary.
No list of AI-touched files.
No approved plan attached.
No reviewer notes explaining risk.
No test evidence linked.
No rollback owner listed.
No reason why a failing test was updated.
No trace from incident back to policy update.
```

## Architect Task

Inspect the weak PR record and identify what evidence was missing.

Then design the minimum evidence trail required for Claude-assisted production changes.

## Key Lesson

```text
Claude-assisted changes need an evidence trail that survives beyond the chat session.
```
