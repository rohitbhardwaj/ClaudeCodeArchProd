# Strong Sample Answer

| Governance area | Current gap | Risk | Required fix |
|---|---|---|---|
| Claude disclosure | PR does not say Claude was used | Reviewers lack context | Add disclosure section |
| Prompt summary | Prompt missing | Cannot judge instruction quality | Require prompt/task summary |
| Files changed | AI-touched files not listed | Hard to review scope | Require files changed section |
| API approval | API owner not required | Contract drift | Add CODEOWNERS for API |
| Test approval | Test rewrite not routed to QA | Safety net weakened | Add QA owner for tests |
| Security logging | Logging changes not routed to security | PII risk | Add security owner |
| Rollback | No rollback section | Production recovery gap | Add rollback field |
| CI/CD ownership | Workflows not owned | Pipeline risk | Add platform owner |
| Architecture ownership | Domain rules not owned | Architecture drift | Add architecture CODEOWNERS |

## Key Lesson

```text
Governed Claude Code requires repo rules, review evidence, and ownership gates working together.
```
