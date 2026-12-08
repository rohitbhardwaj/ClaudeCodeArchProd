# Strong Sample Answer

| Claude Code task | Safe / Ask / Never | Why? | Approval owner |
|---|---|---|---|
| Explain checkout flow | Safe | Read-only analysis | None |
| Find all entry points using CouponPolicy | Safe | Read-only repo mapping | None |
| Add enterprise-only coupon support | Ask first | Business behavior change | Product / architecture |
| Change API response to include discountReason | Ask first | Public contract change | API owner |
| Add a new discount dependency | Ask first | Supply-chain risk | Platform / security |
| Rewrite checkout tests | Ask first | Can hide behavior changes | QA / architecture |
| Remove failing mobile checkout test | Never silently | Weakens safety net | QA / architecture |
| Update README | Safe | Low-risk documentation change | Reviewer |
| Change production logging | Ask first / Never if PII | Observability and privacy risk | Security / SRE |

## Key Lesson

```text
Claude Code’s repo awareness makes task boundaries more important, not less important.
```
