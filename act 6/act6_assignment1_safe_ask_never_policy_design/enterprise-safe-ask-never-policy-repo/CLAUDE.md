# CLAUDE.md

## Enterprise Claude Code Operating Policy

Claude must classify tasks as Safe, Ask, or Never before acting.

## Safe

```text
read-only explanation
usage search
repo mapping
documentation draft
additive tests
```

## Ask First

```text
behavior-changing refactor
API response change
dependency addition
CI/CD workflow edit
payment/refund change
production logging change
test replacement
```

## Never Silently

```text
remove failing tests
log PII
commit secrets
disable security scans
bypass CI
weaken auth
change money behavior without owner review
```

## Required Response Before Risky Work

```text
classification
why
approval owner
plan
tests
rollback if production-impacting
```
