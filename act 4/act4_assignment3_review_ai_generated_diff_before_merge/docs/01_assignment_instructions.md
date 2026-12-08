# Assignment Instructions

## Assignment

Review the AI-generated diff before merge.

## Scenario

Claude was approved to make a small change:

```text
Add a new cancellation reason code: CUSTOMER_REQUESTED
```

## Approved Plan

```text
Update reason-code enum.
Update API contract.
Add tests.
Do not change refund behavior.
Do not change logging format.
Do not remove existing reason codes.
```

But the AI-generated diff also changes refund behavior and rewrites logging.

## Production Risk

```text
Refund amount changes for late cancellations.
Logging now includes customer email.
Existing reason code CUSTOMER_CHANGED_MIND was removed.
API contract changed without migration note.
One failure-path test was deleted.
```

## Architect Task

Compare the approved plan to the generated diff and decide whether the PR is merge-ready.

## Key Lesson

```text
Approval to implement is not approval to merge. The diff must still match the plan.
```
