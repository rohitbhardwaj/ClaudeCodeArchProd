# Debrief Script

## Opening

This assignment shows why human review still matters after approval.

## What Went Wrong

```text
Claude added the requested reason code.
But it also changed refund behavior.
It added customer email to logs.
It removed an existing reason code.
It changed API contract without migration note.
It deleted a failure-path test.
```

## Correct Decision

```text
The PR is not merge-ready.
```

## Required Changes

```text
Revert refund behavior.
Remove customer email from logs.
Restore CUSTOMER_CHANGED_MIND.
Add API migration/compatibility note.
Restore failure-path test.
Confirm diff matches approved plan.
Rerun tests and owner reviews.
```

## Closing Line

A generated diff must be reviewed against the plan, not just against the compiler.
