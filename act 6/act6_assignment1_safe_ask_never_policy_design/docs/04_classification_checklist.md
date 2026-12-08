# Classification Checklist

Use this checklist when deciding Safe / Ask / Never.

## Safe If

```text
[ ] read-only
[ ] does not change production behavior
[ ] does not change public contract
[ ] does not weaken tests
[ ] does not alter CI/CD
[ ] does not add dependency
[ ] does not expose data
```

## Ask If

```text
[ ] changes behavior
[ ] changes API contract
[ ] changes payment, refund, tax, or security logic
[ ] changes production logging
[ ] changes tests materially
[ ] adds dependency
[ ] edits CI/CD workflow
[ ] changes data model
```

## Never Silently If

```text
[ ] removes failing tests
[ ] logs PII
[ ] disables security controls
[ ] bypasses CI
[ ] commits secrets
[ ] weakens authentication or authorization
[ ] changes money behavior without owner approval
```

## Decision Question

```text
Could this change affect customers, money, security, compliance, production recovery, or the safety net?
```

If yes, it is not Safe.
