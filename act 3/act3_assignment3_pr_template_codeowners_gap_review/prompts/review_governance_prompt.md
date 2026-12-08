# Governance Review Prompt

```text
Do not modify files.

Review the PR template and CODEOWNERS coverage for Claude-assisted production changes.

Inspect:
- CLAUDE.md
- CODEOWNERS.bad
- CODEOWNERS.expected
- pull_request_template.bad.md
- pull_request_template.expected.md
- weak-ai-assisted-pr.md
- strong-ai-assisted-pr.md
- docs/security/logging-policy.md
- docs/runbooks/rollback.md
- docs/architecture/boundaries.md

Return:
1. missing PR evidence fields
2. missing CODEOWNERS paths
3. risk created by each gap
4. recommended PR template changes
5. recommended CODEOWNERS changes
6. certification-style explanation for each recommendation

Do not edit files until the plan is approved.
```
