# Completed Refactor Review Worksheet — Strong Example

| Review area | Expected behavior | Diff changed? | Risk |
|---|---|---|---|
| Expired coupons | Reject expired coupons | Yes, expired coupons accepted | Revenue / policy violation |
| Enterprise-only coupons | Standard customers cannot use them | Yes, eligibility check weakened | Unauthorized discount |
| Null coupon | Null-safe invalid response | Yes, throws exception | Runtime failure |
| Reason code | Preserve `DISCOUNT_NOT_ALLOWED` | Yes, changed to `INVALID_DISCOUNT` | Contract / observability drift |
| Tests | Preserve edge cases | Yes, edge-case test removed | Regression risk |
| Scope | Refactor only | Yes, behavior changed | Unapproved change |
| Merge readiness | Behavior unchanged | No | Request changes |
