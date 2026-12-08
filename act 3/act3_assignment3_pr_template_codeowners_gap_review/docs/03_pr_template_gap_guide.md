# PR Template Gap Guide

## Weak PR Template

A weak PR template asks only:

```text
What changed?
How was it tested?
```

This is not enough for Claude-assisted work.

## Required Claude-Assisted PR Evidence

A strong PR template should require:

```text
Claude usage disclosure
prompt/task summary
files changed by Claude
human edits after Claude
risk areas
architecture impact
API impact
test impact
security/logging impact
rollback plan
approval owners
```

## Why This Matters

Reviewers need to know:

```text
what Claude was asked to do
what scope Claude touched
whether tests were changed
whether public contracts changed
whether security or logging changed
whether rollback exists
who must approve
```

## Strong Rule

```text
If Claude touched the work, reviewers need enough evidence to review both the code and the instruction quality.
```
