# CLAUDE.md

## Evidence Rule

For production-impacting Claude-assisted changes, the PR must include durable evidence.

Required:

```text
prompt/task summary
approved plan
AI-touched files
human edits after Claude
risk classification
test evidence
rollback owner
reviewer notes
incident traceability
policy feedback
```

## Never

```text
Do not merge production-impacting Claude-assisted work without an evidence trail.
Do not update failing tests without explanation.
Do not omit rollback owner.
```
