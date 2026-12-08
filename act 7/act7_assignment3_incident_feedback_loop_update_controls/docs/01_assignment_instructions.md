# Assignment Instructions

## Assignment

Incident Feedback Loop: Update the Controls

## Scenario

A Claude-assisted PR caused a production issue in customer support logging.

Claude added this field to logs:

```text
customerEmail
```

The change was intended to help support debug tickets faster.

But the logging policy prohibited customer email in production logs.

## What Went Wrong

```text
CLAUDE.md did not clearly say customerEmail is prohibited.
PR template did not ask whether logging changed.
CODEOWNERS did not route logging changes to security/SRE.
CI did not scan for PII fields in logs.
The reviewer focused on functionality, not privacy.
Training examples did not cover logging risks.
```

## Architect Task

Identify which controls failed and update the governance artifacts so the same issue is less likely to recur.

## Key Lesson

```text
A mature Claude Code operating model turns incidents into stronger controls.
```
