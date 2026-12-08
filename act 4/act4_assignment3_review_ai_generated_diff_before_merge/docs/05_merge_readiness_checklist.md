# Merge Readiness Checklist

A Claude-assisted PR is merge-ready only when:

```text
[ ] Diff matches approved plan
[ ] No unrelated behavior changes
[ ] Existing reason codes preserved
[ ] New reason code added correctly
[ ] API contract updated with compatibility/migration note
[ ] Logging format preserved
[ ] No PII added to logs
[ ] Failure-path tests preserved
[ ] New tests added
[ ] Refund behavior unchanged
[ ] Required owner reviews complete
[ ] Rollback note included
```

## Not Merge-Ready If

```text
scope drift exists
PII is added
tests are deleted
behavior changes outside plan
API contract changes lack migration note
```
