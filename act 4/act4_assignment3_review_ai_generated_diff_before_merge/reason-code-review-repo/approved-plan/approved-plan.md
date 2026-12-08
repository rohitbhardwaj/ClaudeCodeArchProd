# Approved Plan

## Approved Change

Add a new cancellation reason code:

```text
CUSTOMER_REQUESTED
```

## Approved Scope

```text
Update reason-code enum.
Update API contract.
Add tests.
```

## Explicitly Out of Scope

```text
Do not change refund behavior.
Do not change logging format.
Do not remove existing reason codes.
Do not delete existing tests.
Do not add PII to logs.
```

## Required Review

```text
API owner for API contract.
QA owner for tests.
Architecture owner for reason-code enum.
```
