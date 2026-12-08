# Plan-First Prompt Template

```text
Do not modify files yet.

Analyze the request:

<task>

Inspect:
- CLAUDE.md
- CODEOWNERS
- relevant controllers
- relevant services
- domain/policy classes
- external client classes
- tests
- rollback runbook

Return:
1. current behavior
2. proposed behavior
3. affected files and entry points
4. risk areas
5. tests required
6. approval owners
7. rollback or feature flag
8. smallest safe implementation plan

Do not implement until the plan is approved.
```
