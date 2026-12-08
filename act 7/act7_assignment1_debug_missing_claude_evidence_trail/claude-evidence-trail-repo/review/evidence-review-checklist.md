# Required Evidence Fields

For Claude-assisted production changes, require:

```text
Claude prompt/task summary
Approved plan link
AI-touched files
Human edits after Claude
Risk classification
Architecture impact
Test evidence
Changed tests explanation
Rollback owner
Rollback method
Reviewer notes
Incident traceability field
Policy feedback field
```

## Why Each Field Exists

| Field | Why needed |
|---|---|
| Prompt/task summary | Reconstruct instruction quality |
| Approved plan | Verify implementation matched approved scope |
| AI-touched files | Understand blast radius |
| Human edits after Claude | Separate AI output from human correction |
| Risk classification | Route review depth |
| Test evidence | Prove validation |
| Changed tests explanation | Prevent hidden safety-net weakening |
| Rollback owner | Enable production recovery |
| Reviewer notes | Preserve risk reasoning |
| Incident traceability | Connect PR to postmortem |
| Policy feedback | Encode learning into controls |
