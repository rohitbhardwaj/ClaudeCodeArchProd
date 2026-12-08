# All Questions and Answers

## Easy

### Does a successful pilot mean the enterprise is ready?

No. A pilot proves value, but enterprise readiness requires repeatable controls.

### Why does CLAUDE.md coverage matter?

Claude needs repo-specific operating guidance.

### Why does PR template evidence matter?

Reviewers need to know Claude was used and what it changed.

### Why does rollback evidence matter?

Production-impacting changes need recovery paths.

## Medium

### Why is no Safe / Ask / Never policy a major gap?

There is no shared authority model.

### Why is inconsistent CODEOWNERS risky?

Risk owners may not be routed to review.

### Why does CI need PII logging scans?

Production logs can accidentally expose sensitive data.

### Why are training/katas required?

Developers need consistent practice.

## Advanced

### Why Pilot with restrictions?

Value is proven, but controls are incomplete.

### What is allowed in restricted pilot?

Read-only analysis, docs updates, additive tests, small approved pilot-repo changes.

### What should be blocked before scale?

Autonomous production-impacting changes and risky changes without owners/gates.

### Certification lesson?

Enterprise readiness depends on control consistency, not isolated success.

## Certification Style

### No Safe/Ask/Never and inconsistent CODEOWNERS?

Pilot with restrictions or not ready, depending on risk.

### Strongest readiness evidence?

Consistent governance baseline and review controls across repos.

### 6 of 20 repos have CLAUDE.md?

Most repos lack agent-readable guidance.

### Only 5 repos have AI disclosure?

Reviewers lack transparency and prompt context.

### Security wants dependency controls?

Add dependency policy and CI dependency scans.

### SRE wants rollback evidence?

Require PR template and rollback runbook.

### Allowed during restricted pilot?

Read-only analysis and documentation updates.

### Rollout lesson?

Scale controls before Claude Code usage.
