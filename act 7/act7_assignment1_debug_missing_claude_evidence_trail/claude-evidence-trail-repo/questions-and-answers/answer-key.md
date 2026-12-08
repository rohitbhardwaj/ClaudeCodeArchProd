# All Questions and Answers

## Easy

### Why is prompt/task summary important?

It shows what Claude was asked to do.

### Why list AI-touched files?

To understand what Claude changed.

### Why include test evidence?

To prove the change was validated.

### Why include rollback owner?

Production incidents need a responsible recovery owner.

## Medium

### Why is an approved plan required?

It proves the team agreed on scope before implementation.

### Why record human edits after Claude?

To distinguish AI-generated output from human corrections.

### Why require reviewer notes?

To preserve risk reasoning.

### Why should postmortems update controls?

So the same failure is less likely to repeat.

## Advanced

### What is durable evidence?

Evidence stored in PRs, plans, runbooks, or repo artifacts that survives beyond chat.

### Observability vs evidence trail?

Runtime behavior vs engineering decision history.

### Why is incident traceability a governance control?

It connects failures back to PRs, prompts, tests, reviewers, and policy updates.

### Certification lesson?

Claude-assisted production change must be reconstructable.

## Certification Style

### No prompt summary or AI-touched files?

Missing evidence trail.

### Where capture evidence?

PR template and linked artifacts.

### Test updated without reason?

Missing test-change rationale.

### Postmortem does not update controls?

Incident learning was not encoded.

### Reconstruct approved scope?

Approved plan and AI-touched files.

### Why record human edits?

Distinguish generated output from human corrections.

### Evidence-trail lesson?

Claude-assisted changes need durable evidence beyond chat.
