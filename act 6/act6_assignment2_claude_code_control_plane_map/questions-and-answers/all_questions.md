# All Questions and Answers

## Easy

### Where should repo-specific Claude rules live?

`CLAUDE.md`.

### Where should approval owners live?

`CODEOWNERS`.

### Where should Claude usage disclosure live?

PR template.

### Where should rollback evidence live?

PR template and runbook.

## Medium

### Why should API contract checks live in CI?

CI can automatically enforce contract safety.

### Why dependency scans in CI and policy?

Policy defines the rule; CI enforces it.

### Why PII logging scans in CI and security policy?

Security policy defines forbidden data; CI detects violations.

### Why training examples in katas/playbooks?

Policy needs practice for consistent adoption.

## Advanced

### Why is CLAUDE.md not enough?

It guides Claude but does not route reviewers, enforce CI, or capture evidence.

### Review evidence vs enforcement?

PR template helps humans review; CI automatically checks risks.

### Minimum enterprise baseline?

CLAUDE.md, Safe/Ask/Never, CODEOWNERS, PR template, CI checks, rollback evidence, training.

### Certification lesson?

Choose control location based on who or what must use it.

## Certification Style

### Repo-specific rules?

CLAUDE.md.

### API reviewer routing?

CODEOWNERS.

### Claude disclosure and prompt summary?

PR template.

### API contract checks?

CI workflow.

### PII logging rules?

Security policy and CI workflow.

### AI-touched files?

PR template.

### Rollback evidence?

PR template and runbook.

### Control-plane lesson?

Governance spans guidance, ownership, review evidence, CI, runbooks, and training.
