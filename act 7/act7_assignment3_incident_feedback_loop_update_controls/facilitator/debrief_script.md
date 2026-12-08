# Debrief Script

## Opening

This incident should not end with “be more careful.”

## Failed Controls

```text
CLAUDE.md was unclear.
PR template did not ask about logging.
CODEOWNERS missed security/SRE routing.
CI did not scan for PII logging.
Tests did not forbid customerEmail.
Reviewer checklist missed privacy.
Training lacked logging-risk examples.
Metrics did not track PII findings.
```

## Mature Response

```text
Update controls.
Add automated checks.
Add tests.
Train reviewers.
Track recurrence.
```

## Closing Line

Incidents become governance maturity only when lessons are encoded into the control plane.
