# All Questions and Answers

## Easy

### Why was customerEmail in logs a problem?

Customer email is PII.

### Why update CLAUDE.md?

Claude needs clear repo-readable rules.

### Why update PR template?

Reviewers need to know whether logging changed.

### Why add training?

Developers need examples of risky logging changes.

## Medium

### Why route logging changes to security/SRE?

Logging changes can create privacy and observability risk.

### Why add CI PII scan?

Automated checks catch forbidden fields before merge.

### Why add tests for forbidden fields?

Tests prevent the same logging regression.

### Why track PII findings?

Metrics show whether controls are working.

## Advanced

### Why is “be more careful” insufficient?

It does not change the system of controls.

### Code fix vs control fix?

Code fix removes the issue; control fix reduces recurrence.

### Which controls update?

CLAUDE.md, PR template, CODEOWNERS, CI, policy, tests, checklist, training, metrics.

### Certification lesson?

Fix root governance causes, not just code.

## Certification Style

### Postmortem says “be more careful”?

Missing control updates.

### Route logging to security/SRE?

CODEOWNERS.

### Prohibit customerEmail?

CLAUDE.md.

### Automatic detection?

CI workflow scan.

### PR template missing logging question?

Add logging/security risk section.

### Test to add?

Forbidden-fields logging test.

### Incident lesson?

Turn incidents into stronger controls.
