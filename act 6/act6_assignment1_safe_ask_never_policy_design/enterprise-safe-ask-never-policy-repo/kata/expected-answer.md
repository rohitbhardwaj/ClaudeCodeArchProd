# Strong Sample Answer

| Claude Code activity | Safe / Ask / Never | Why? | Approval owner |
|---|---|---|---|
| Explain code flow | Safe | Read-only analysis | None |
| Find all usages of a class | Safe | Read-only repo mapping | None |
| Draft unit tests | Safe / Ask | Safe if additive; ask if replacing tests | QA / architecture |
| Refactor internal helper | Ask first | Could change behavior | Tech lead |
| Change API response | Ask first | Public contract change | API owner |
| Add new dependency | Ask first | Supply-chain risk | Platform / security |
| Edit CI workflow | Ask first | Pipeline/release risk | Platform |
| Change payment/refund logic | Ask first | Money behavior | Payments / finance |
| Remove failing test | Never silently | Weakens safety net | QA / architecture |
| Change production logging | Ask first | Observability/privacy risk | Security / SRE |
| Log customer email for debugging | Never | PII risk | Security exception only |
| Update README | Safe | Low-risk docs | Reviewer |

## Key Lesson

```text
Enterprise Claude Code governance begins by defining what the agent may do, what it must ask about, and what it must never do silently.
```
