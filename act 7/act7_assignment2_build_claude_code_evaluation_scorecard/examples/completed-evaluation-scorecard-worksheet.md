# Strong Sample Answer

| Evaluation area | Metric | Good signal | Bad signal |
|---|---|---|---|
| Speed | Cycle time | Faster with stable quality | Faster but more rework |
| Correctness | Defects escaped | No increase in bugs | More incidents |
| Scope control | Diff vs approved plan | Diff matches plan | Scope drift |
| Test quality | Meaningful coverage | Failure/edge tests added | Only happy-path tests |
| Review rework | Review iterations | Fewer targeted changes | More vague rework |
| Security/compliance | Findings | No new PII/secrets | PII/logging findings |
| Dependency safety | Dependency scan status | Approved clean deps | Unreviewed dependency |
| Rollback readiness | Rollback field complete | Clear disable/revert path | Missing rollback |
| Maintainability | Architecture fit | Right-layer changes | Wrong-layer patches |
| Incident learning | Control updates | Lessons encoded | Same issue repeats |

## Key Lesson

```text
Claude Code success must be measured by governed outcomes, not just speed.
```
