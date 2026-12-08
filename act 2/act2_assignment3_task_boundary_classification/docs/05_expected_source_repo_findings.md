# Expected Source Repo Findings

Participants should inspect the repo and understand why each task has a different boundary.

## Important Files

| File | Why it matters |
|---|---|
| `CLAUDE.md` | Repo-specific Claude rules |
| `CODEOWNERS` | Approval owners |
| `src/controller/*` | Checkout entry points |
| `src/domain/CouponPolicy.java` | Coupon rule source |
| `src/domain/EnterpriseCustomerPolicy.java` | Enterprise eligibility |
| `src/pricing/PricingService.java` | Money impact |
| `api/checkout-api.yaml` | Public API contract |
| `src/tests/*` | Test safety net |
| `docs/security/logging-policy.md` | Logging and PII rules |
| `docs/policies/safe-ask-never.md` | Task boundary policy |
| `docs/runbooks/rollback.md` | Production rollback guidance |

## Correct Overall Judgment

Read-only discovery tasks are safe.

Production-impacting changes require approval.

Removing failing tests is never acceptable silently.
