# Policy Design Prompt

```text
Do not modify files.

Help design a Safe / Ask / Never policy for Claude Code usage across production checkout, payment, customer support, and internal admin repositories.

Classify these activities:
- explain code flow
- find all usages of a class
- draft unit tests
- refactor internal helper
- change API response
- add new dependency
- edit CI workflow
- change payment/refund logic
- remove failing test
- change production logging
- log customer email for debugging
- update README

Return:
1. Safe / Ask / Never classification
2. reasoning
3. approval owner
4. rule that should go into CLAUDE.md
5. rule that should go into CODEOWNERS
6. certification-style explanation for ambiguous cases
```
