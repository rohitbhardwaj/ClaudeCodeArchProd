# Act 7 Assignment 1 — Debug the Missing Claude Evidence Trail

## Theme

Claude-assisted changes need an evidence trail that survives beyond the chat session.

## Scenario

A production incident occurs after a Claude-assisted PR was merged.

The issue:

```text
Checkout totals are incorrect for some enterprise customers.
```

The team tries to reconstruct what happened, but the PR evidence is weak.

## Missing Evidence

```text
No Claude prompt/task summary.
No list of AI-touched files.
No approved plan attached.
No reviewer notes explaining risk.
No test evidence linked.
No rollback owner listed.
No reason why a failing test was updated.
No trace from incident back to policy update.
```

## Architect Task

Participants inspect the weak PR record and identify what evidence was missing.

Then they design the minimum evidence trail required for Claude-assisted production changes.

## Key Lesson

```text
Claude-assisted changes need an evidence trail that survives beyond the chat session.
```

## Included Artifacts

- Assignment instructions
- Evidence-trail guide
- Participant worksheet
- Missing evidence checklist
- Strong sample answer
- Evidence trail model
- Required fields guide
- Facilitator guide
- Debrief script
- Scoring rubric
- Completed worksheet example
- PR evidence template
- Postmortem template
- Claude evidence review prompt
- One-page handout
- Complete `claude-evidence-trail-repo` source simulation
- Weak and strong Claude-assisted PR records
- Incident report, timeline, and postmortem artifacts
- Observability model and required evidence fields
- Source files, tests, runbook, training docs, PR template, CI workflow
- Dedicated certification-style Q&A with easy, medium, advanced, and scenario questions
- Machine-readable answer key
