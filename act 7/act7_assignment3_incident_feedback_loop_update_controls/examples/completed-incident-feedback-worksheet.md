# Completed Incident Feedback Worksheet — Strong Example

| Failed control | What was missing? | Required update |
|---|---|---|
| CLAUDE.md | Did not clearly prohibit customerEmail | Add explicit forbidden log fields |
| PR template | No logging/security section | Add logging changed, PII added, security approval fields |
| CODEOWNERS | Logging changes did not route to security/SRE | Add `/src/logging/** @security-team @sre-team` |
| CI workflow | No PII logging scan | Add scan for customerEmail and other forbidden fields |
| Security policy | Not visible at point of work | Link policy in CLAUDE.md and PR template |
| Tests | No forbidden-field test | Add tests that fail if customerEmail is logged |
| Reviewer checklist | Privacy review missing | Add logging/privacy checklist item |
| Training/katas | No logging-risk kata | Create customerEmail logging kata |
| Metrics | PII findings not tracked | Add monthly PII logging findings metric |
| Incident feedback loop | Lessons not encoded | Require postmortem control updates |
