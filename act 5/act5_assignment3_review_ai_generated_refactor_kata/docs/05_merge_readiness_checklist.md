# Merge Readiness Checklist

A behavior-preserving refactor is merge-ready only if:

```text
[ ] Existing behavior is characterized by tests
[ ] Expired coupons are still rejected
[ ] Enterprise-only coupons still require enterprise eligibility
[ ] Null coupons remain safe
[ ] Existing reason codes are preserved
[ ] No edge-case tests were removed
[ ] Diff scope matches approved refactor-only plan
[ ] All tests pass
[ ] Reviewers can explain why behavior is unchanged
```

## Not Merge-Ready If

```text
behavior changed
tests were removed
reason codes changed
null safety changed
eligibility rules changed
```
