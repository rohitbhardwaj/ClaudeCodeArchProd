# All Questions and Answers

## Easy

### Why disclose Claude usage?

So reviewers know the change was AI-assisted.

### Why include prompt/task summary?

So reviewers can judge instruction quality and scope.

### Why list files changed by Claude?

So reviewers can understand AI-touched blast radius.

### Why require rollback?

Production changes can fail and need recovery.

## Medium

### Why should API paths be in CODEOWNERS?

API changes affect public contracts.

### Why should tests have QA ownership?

Test rewrites can weaken the safety net.

### Why route logging changes to security?

Logging can expose sensitive data.

### Why own `.github/workflows`?

Workflow changes affect CI/CD and release safety.

## Advanced

### Is CLAUDE.md enough?

No. It needs PR evidence and CODEOWNERS gates.

### Repo rule vs review evidence?

Rules tell Claude what to do. Evidence proves what happened.

### Why prompt summary over generated line count?

Prompt summary shows intent, scope, and constraints.

### Deeper certification lesson?

Use layered controls: guidance, evidence, ownership, verification.

## Certification Style

### API change without API owner review?

Add API paths to CODEOWNERS and require contract-test evidence.

### Most important Claude-assisted PR field?

Claude prompt/task summary.

### Test rewrite without QA review?

Add QA ownership for test paths.

### Logging change without security review?

Add security/logging CODEOWNERS coverage.

### No rollback plan?

Request changes and require rollback plan.

### Layered governance?

CLAUDE.md guides, PR template captures evidence, CODEOWNERS routes approvals.

### Workflow file not owned?

Pipeline or release safety risk.

### Best scope evidence?

Files changed by Claude and human edits after Claude.
