# Pilot With Restrictions

## Decision

```text
Pilot with restrictions.
```

## Allowed

```text
read-only analysis
documentation updates
additive tests
small approved code changes in pilot repos only
```

## Blocked

```text
autonomous production-impacting changes
payment/refund/tax/security changes without owners
API changes without owner review
dependency additions without security scan
CI workflow edits without platform review
test removal or replacement without QA/architecture approval
```

## Before Scale

```text
baseline CLAUDE.md
Safe / Ask / Never policy
CODEOWNERS baseline
PR template evidence
minimum CI gates
rollback evidence
training katas
metrics scorecard
incident feedback loop
```
