# Strong Sample Answer

| Readiness area | Score 0–5 | Evidence | Gap | Recommendation |
|---|---:|---|---|---|
| `CLAUDE.md` coverage | 2 | 6 of 20 repos | Most repos missing guidance | Create baseline template |
| Safe / Ask / Never policy | 1 | No formal policy | No authority model | Define enterprise policy |
| CODEOWNERS coverage | 2 | Inconsistent | Risk owners missing | Standardize required owners |
| PR template evidence | 2 | 5 repos disclose Claude | Weak review evidence | Add AI sections |
| CI/security gates | 2 | Limited scans | PII/dependency gaps | Add minimum gates |
| Test expectations | 3 | Some teams have CI | Quality varies | Define test minimums |
| Rollback process | 2 | SRE concern | Not consistent | Require rollback fields |
| Training/katas | 1 | No common program | Inconsistent usage | Run Act 5 katas |
| Metrics/adoption tracking | 1 | No metrics | Cannot prove value/safety | Add scorecard |
| Incident feedback loop | 1 | Informal | Lessons not encoded | Monthly review loop |

## Rollout Decision

```text
Pilot with restrictions.
```

## Recommended Restrictions

```text
Allow read-only analysis.
Allow documentation updates.
Allow additive tests.
Allow small approved code changes in pilot repos only.
Block autonomous production-impacting changes.
Require CLAUDE.md, CODEOWNERS, PR template, CI gates, rollback evidence, and trained reviewers before scale.
```

## Key Lesson

```text
Enterprise rollout should scale controls before it scales Claude Code usage.
```
