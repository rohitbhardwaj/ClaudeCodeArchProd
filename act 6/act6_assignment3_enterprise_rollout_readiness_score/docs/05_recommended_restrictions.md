# Recommended Restrictions

## Allowed Immediately

```text
read-only code explanation
repository mapping
documentation updates
additive tests
prompt drafting
small approved changes in pilot repos
```

## Allowed Only in Pilot Repos

```text
small code changes with approved plan
behavior-preserving refactors with characterization tests
non-production changes with PR evidence
```

## Block Until Baseline Controls Exist

```text
autonomous production-impacting changes
payment/refund/tax/security behavior changes
API contract changes without owner review
dependency additions without security scan
CI/CD workflow edits without platform review
production logging changes without security/SRE review
test removal or replacement without QA/architecture approval
```

## Minimum Baseline Before Scale

```text
CLAUDE.md in every repo
Safe / Ask / Never policy
CODEOWNERS baseline
PR template with Claude disclosure
CI security/dependency/API gates
rollback evidence for production changes
training/katas
metrics scorecard
incident feedback loop
```
