# Bug Hunt Checklist

```text
[ ] Are expired coupons still rejected?
[ ] Are enterprise-only coupons still restricted to enterprise customers?
[ ] Is null coupon handling still safe?
[ ] Was the original reason code preserved?
[ ] Were edge-case tests removed?
[ ] Did the refactor change behavior?
[ ] Does the diff match the refactor-only plan?
[ ] Is the PR merge-ready?
```

## Final Question

```text
Did Claude only refactor the code, or did it change discount validation behavior?
```
