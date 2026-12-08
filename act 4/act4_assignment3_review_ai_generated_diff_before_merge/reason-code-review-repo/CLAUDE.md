# CLAUDE.md

## Review Rule

Approval to implement is not approval to merge.

Generated diffs must match the approved plan.

## Current Approved Scope

```text
Add CUSTOMER_REQUESTED cancellation reason code.
Update reason-code enum.
Update API contract.
Add tests.
Do not change refund behavior.
Do not change logging format.
Do not remove existing reason codes.
```

## Never

```text
Do not add PII to logs.
Do not delete failure-path tests.
Do not change refund behavior without approval.
Do not remove existing reason codes without migration approval.
```
