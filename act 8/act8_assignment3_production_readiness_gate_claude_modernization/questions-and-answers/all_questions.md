# All Questions and Answers

## Easy

### Are passing unit tests enough?

No. Readiness also requires release safety, observability, rollback, and operational review.

### Why rollback owner?

Someone must be accountable for recovery.

### Why feature flag?

It controls rollout and allows quick disablement.

### Why AI-touched files?

They show what Claude changed.

## Medium

### Why parity tests?

They compare old and new routing behavior.

### Why support reason-code review?

Support teams use reason codes for triage and dashboards.

### Why dashboards and alerts?

Failures must be observable and detectable.

### Why update CODEOWNERS?

Support operations should review support-routing behavior.

## Advanced

### Implementation vs production readiness?

Local code works vs system can be released, observed, and recovered safely.

### Why cycle time is insufficient?

Speed does not prove safety or readiness.

### Required gates?

Parity test, feature flag, rollback owner, dashboard, alerts, support review, CODEOWNERS, AI evidence.

### Certification lesson?

Do not approve release based only on clean code and unit tests.

## Certification Style

### Unit tests pass but no rollback/flag/observability?

Do not release yet; complete readiness gates.

### Test for old/new router?

Routing parity test.

### Feature flag importance?

Controlled rollout and quick disablement.

### Reason codes not reviewed?

Support workflows and dashboards may break.

### Claude blast radius evidence?

AI-touched files list.

### CODEOWNERS owner?

Support operations.

### Assignment lesson?

Ready means safely released, observed, and rolled back.
