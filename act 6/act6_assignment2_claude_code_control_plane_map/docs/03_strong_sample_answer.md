# Strong Sample Answer

| Control needed | Where should it live? | Why? |
|---|---|---|
| Repo-specific Claude rules | `CLAUDE.md` | Agent-readable guidance |
| Safe / Ask / Never policy | `CLAUDE.md`, engineering handbook | Clear authority boundaries |
| Architecture boundaries | Architecture docs, `CLAUDE.md` | Prevent wrong-layer changes |
| Approval owners | `CODEOWNERS` | Automatic review routing |
| Claude usage disclosure | PR template | Review transparency |
| Prompt/task summary | PR template | Review instruction quality |
| AI-touched files list | PR template | Review blast radius |
| API contract checks | CI workflow | Enforce public contract safety |
| Dependency scans | CI workflow, dependency policy | Supply-chain control |
| PII logging scans | CI workflow, security policy | Privacy and compliance |
| Test coverage expectations | PR template, CI | Prevent weak safety nets |
| Rollback evidence | PR template, runbook | Production recovery |
| Training examples | Katas, internal playbook | Team adoption and consistency |

## Key Lesson

```text
Claude Code governance is a control plane, not a single document.
```
