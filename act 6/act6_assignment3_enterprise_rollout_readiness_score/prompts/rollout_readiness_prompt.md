# Rollout Readiness Prompt

```text
Do not modify files.

Assess Claude Code rollout readiness for an enterprise with this current state:
- 6 repos have CLAUDE.md
- 14 repos do not
- only 5 repos have AI disclosure in PR templates
- CODEOWNERS coverage is inconsistent
- CI does not scan for PII logging in most repos
- developers have no common prompt library
- no formal Safe / Ask / Never policy exists
- security wants dependency controls before rollout
- SRE wants rollback evidence for production-impacting changes

Return:
1. readiness score 0–5 for each area
2. evidence
3. gap
4. recommendation
5. rollout decision: Ready to scale, Pilot with restrictions, or Not ready
6. recommended restrictions
7. top 5 actions before scale
8. certification-style reasoning
```
