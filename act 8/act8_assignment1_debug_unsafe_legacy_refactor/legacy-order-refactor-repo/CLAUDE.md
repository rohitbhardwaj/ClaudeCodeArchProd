# CLAUDE.md

## Legacy Refactor Rule

For legacy modernization, do not change behavior unless explicitly approved.

## Required Before Refactor

```text
approved plan
characterization tests
known operational contracts
error-code preservation
logging preservation
rollback plan
```

## Never Silently

```text
remove retry wrappers
change support-facing error codes
change dashboard-compatible logging
remove duplicate-handling tests
simplify null handling without tests
```
