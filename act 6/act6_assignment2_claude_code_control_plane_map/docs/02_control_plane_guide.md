# Claude Code Control Plane Guide

## What Is a Control Plane?

A control plane is the set of places where governance is encoded, enforced, reviewed, and taught.

It includes:

```text
CLAUDE.md
engineering handbook
architecture docs
CODEOWNERS
PR template
CI workflows
security policies
dependency policies
rollback runbooks
training katas
internal playbook
```

## Why One Document Is Not Enough

`CLAUDE.md` guides Claude, but it does not automatically:

```text
route reviewers
force PR disclosure
run contract tests
scan dependencies
detect PII logging
prove rollback readiness
train developers
```

## Strong Principle

```text
Put the control where it can actually work.
```

Examples:

```text
Agent-readable rules → CLAUDE.md
Reviewer routing → CODEOWNERS
Review evidence → PR template
Automated enforcement → CI
Recovery process → runbook
Team learning → katas/playbook
```
