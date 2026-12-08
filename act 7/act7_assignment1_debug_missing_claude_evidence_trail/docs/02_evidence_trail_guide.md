# Evidence Trail Guide

## Why Evidence Trails Matter

Claude-assisted engineering often begins in a chat or local session, but production incidents happen later.

If evidence stays only in the chat, the team cannot reliably reconstruct:

```text
what Claude was asked
what files Claude touched
what plan was approved
what humans changed after Claude
what risks were accepted
what tests proved safety
who owned rollback
what incident lessons updated controls
```

## Strong Rule

```text
If a Claude-assisted change can affect production, the PR must carry durable evidence.
```

## Minimum Durable Evidence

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
