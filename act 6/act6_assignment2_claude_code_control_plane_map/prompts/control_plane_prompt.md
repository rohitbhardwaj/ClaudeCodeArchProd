# Control Plane Mapping Prompt

```text
Do not modify files.

Create a Claude Code control plane map for an enterprise where:
- some repos have CLAUDE.md
- PR templates are inconsistent
- CODEOWNERS coverage is inconsistent
- CI pipelines do not consistently scan for API, dependency, or PII logging risk
- teams lack common training examples

Map these controls:
- repo-specific Claude rules
- Safe / Ask / Never policy
- architecture boundaries
- approval owners
- Claude usage disclosure
- prompt/task summary
- AI-touched files list
- API contract checks
- dependency scans
- PII logging scans
- test coverage expectations
- rollback evidence
- training examples

Return:
1. where each control should live
2. why it belongs there
3. what failure occurs if it is missing
4. minimum baseline for enterprise rollout
5. certification-style explanation
```
