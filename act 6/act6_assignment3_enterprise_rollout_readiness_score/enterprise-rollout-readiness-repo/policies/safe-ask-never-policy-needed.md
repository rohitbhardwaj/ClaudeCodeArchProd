# Safe / Ask / Never Policy Needed

Current state:

```text
No formal enterprise policy exists.
```

Recommendation:

```text
Define Safe / Ask / Never before broad rollout.
```

Minimum policy:

```text
Safe: read-only analysis, docs updates, additive tests
Ask: behavior changes, API changes, dependencies, CI edits, logging, payment/refund
Never silently: remove failing tests, log PII, commit secrets, disable security scans
```
