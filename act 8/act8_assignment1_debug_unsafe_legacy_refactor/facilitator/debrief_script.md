# Debrief Script

## Opening

Legacy modernization is high leverage, but also high risk.

## What Went Wrong

```text
The refactor changed validation.
Duplicate handling was weakened.
Retry behavior changed.
Error codes changed.
Logging changed.
Null behavior changed.
Tests were removed.
```

## Correct Decision

```text
The PR is not merge-ready.
```

## Required Fix

```text
Restore behavior.
Add characterization tests.
Split modernization into smaller PRs.
Preserve support-facing contracts.
```

## Closing Line

Cleaner legacy code is valuable only when production behavior remains safe.
