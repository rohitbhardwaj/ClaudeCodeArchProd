# Bug Hunt Checklist

```text
[ ] Did the diff add CUSTOMER_REQUESTED?
[ ] Did it remove CUSTOMER_CHANGED_MIND?
[ ] Did it change refund behavior?
[ ] Did it change logging format?
[ ] Did it add customer email to logs?
[ ] Did it change API contract without migration note?
[ ] Did it delete a failure-path test?
[ ] Did it exceed the approved plan?
[ ] Are owner approvals still valid after scope drift?
```

## Final Question

```text
Does the diff match the approved plan exactly enough to merge?
```
