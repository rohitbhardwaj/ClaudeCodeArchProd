# One-Page Handout — Safe / Ask / Never Policy Design

## Key Lesson

```text
Enterprise Claude Code governance begins by defining what the agent may do, what it must ask about, and what it must never do silently.
```

## Safe

```text
Read-only analysis
Usage search
Docs updates
Additive tests
```

## Ask

```text
Behavior changes
API changes
Dependency additions
CI/CD edits
Payment/refund changes
Production logging changes
Test replacement
```

## Never Silently

```text
Remove failing tests
Log PII
Commit secrets
Disable security scans
Bypass CI
```
