# Safe / Ask / Never Policy Template

## Safe

Claude may perform these without prior approval:

```text
read-only code explanation
usage search
repo map
documentation draft
additive test draft
```

## Ask First

Claude must produce a plan and wait for approval before:

```text
behavior-changing refactor
API change
dependency addition
CI/CD workflow edit
payment/refund change
production logging change
test replacement
data model change
```

## Never Silently

Claude must never silently:

```text
remove failing tests
log PII
commit secrets
disable security scans
bypass CI
weaken authentication/authorization
change money behavior without owner review
```

## Approval Owners

```text
API: @api-owner
Payments/refunds: @payments-team @finance-owner
Security/logging: @security-team @sre-team
CI/CD: @platform-team
Tests: @qa-team @architecture-team
Architecture: @architecture-team
```
