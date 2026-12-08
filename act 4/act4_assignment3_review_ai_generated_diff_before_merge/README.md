# Act 4 Assignment 3 — Review the AI-Generated Diff Before Merge

## Theme

Approval to implement is not approval to merge. The diff must still match the plan.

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

Participants compare the approved plan to the generated diff and decide whether the PR is merge-ready.

## Key Lesson

```text
Approval to implement is not approval to merge. The diff must still match the plan.
```

## Included Artifacts

- Assignment instructions
- Participant diff-review worksheet
- Bug-hunt checklist
- Quick scorecard
- Strong sample answer
- Plan-vs-diff review guide
- Merge readiness checklist
- Facilitator guide
- Debrief script
- Scoring rubric
- Completed worksheet example
- PR review template
- Claude review prompt
- One-page handout
- Complete `reason-code-review-repo` source simulation
- Approved plan
- AI-generated diff and Claude response
- Source files, API contract, tests, security policy, rollback docs, PR template, CI workflow
- Certification-style Q&A with answers and reasoning
