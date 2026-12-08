# Act 7 Assignment 3 — Incident Feedback Loop: Update the Controls

## Theme

A mature Claude Code operating model turns incidents into stronger controls.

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

Participants identify which controls failed and update the governance artifacts so the same issue is less likely to recur.

## Key Lesson

```text
A mature Claude Code operating model turns incidents into stronger controls.
```

## Included Artifacts

- Assignment instructions
- Incident-feedback-loop guide
- Participant worksheet
- Failed-control checklist
- Strong sample answer
- Before/after governance artifact guide
- Facilitator guide
- Debrief script
- Scoring rubric
- Completed worksheet example
- Control-update template
- Claude incident-control-update prompt
- One-page handout
- Complete `logging-incident-feedback-loop-repo` source simulation
- `CLAUDE.before.md` and `CLAUDE.after.md`
- `CODEOWNERS.before` and `CODEOWNERS.after`
- PR templates before/after
- CI workflows before/after
- Source logger and tests
- Incident report, RCA, and action items
- Logging-risk training kata
- Security policy, runbook, metrics, reviewer checklist
- Dedicated certification-style Q&A with easy, medium, advanced, and scenario questions
- Machine-readable answer key
