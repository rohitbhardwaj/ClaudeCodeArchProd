# All Questions and Answers

## Easy

### Why is the PR not merge-ready?

Because the diff did more than the approved plan.

### Why is removing an existing reason code risky?

Clients or support workflows may depend on it.

### Why is deleting a failure-path test risky?

It weakens the safety net.

### Why compare diff to approved plan?

To confirm Claude stayed within approved scope.

## Medium

### Why is refund behavior change outside scope?

The approved plan explicitly said not to change refunds.

### Why is customer email in logs a concern?

It may expose PII.

### Why does API contract change need migration note?

Clients may depend on existing enum values or behavior.

### Why rerun owner reviews after scope drift?

Extra changes may need different owners.

## Advanced

### Approved scope vs generated scope?

Approved scope is what humans authorized; generated scope is what Claude changed.

### Can helpful extra changes be merged?

Not without approval.

### Reviewer’s role after Claude implementation?

Validate correctness, scope, safety, tests, security, and plan alignment.

### Certification lesson?

Request changes when diff exceeds approved scope.

## Certification Style

### Claude changed refund behavior outside reason-code task?

Request changes because diff exceeded approved scope.

### Claude adds customer email to logs?

PII risk; security review or removal required.

### Removed existing reason code?

Restore it or require separate approved migration plan.

### Deleted failure-path test?

Restore or justify with approved replacement coverage.

### API contract changed?

API owner required.

### Merge readiness?

Diff matches plan, tests pass, risks addressed, owners approve.

### Helpful refactor outside plan?

Remove or split into separately approved PR.
