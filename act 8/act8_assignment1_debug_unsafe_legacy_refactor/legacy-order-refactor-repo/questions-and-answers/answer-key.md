# All Questions and Answers

## Easy

### Why is the PR not merge-ready?

Because the refactor changed production behavior.

### Why characterization tests?

They capture existing behavior before refactor.

### Why is removing duplicate-order tests risky?

It weakens protection against duplicate order processing.

### Why preserve error codes?

Support dashboards and clients may depend on them.

## Medium

### Why is removing retry wrapper risky?

It changes reliability behavior.

### Why logging format matters?

Dashboards and alerts may parse specific logs.

### Why split modernization?

Smaller PRs reduce blast radius and simplify review/rollback.

### Cleaner code but behavior changed?

Request changes or split behavior change into approved work.

## Advanced

### What is unsafe modernization?

Modernization that changes behavior, contracts, or operational signals without approval.

### What contracts can refactor break?

Validation, duplicates, retry, error codes, logging, null behavior, tests.

### How guide Claude Code?

Plan-first, characterization tests, small slices, preserved contracts, review scope.

### Certification lesson?

Evaluate modernization by behavior preservation and release safety, not cleanliness.

## Certification Style

### Removed retry wrapper?

Request changes because behavior changed.

### Add before refactor?

Characterization tests.

### Error codes changed?

Support dashboards/clients may break.

### Duplicate-order test removed?

Restore or require replacement coverage.

### Logging messages changed?

Observability blind spot.

### Safest large modernization?

Small risk-based slices with characterization tests.

### Assignment lesson?

Modernization is not permission to change behavior accidentally.
