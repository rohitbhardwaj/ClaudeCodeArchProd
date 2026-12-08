# Act 8 Assignment 3 — Production Readiness Gate for Claude-Assisted Modernization

## Theme

Claude-assisted modernization is not ready when the code is done; it is ready when the system can be safely released, observed, and rolled back.

## Scenario

A team completed a Claude-assisted modernization of the customer support routing service.

The team claims it is ready because:

```text
all unit tests pass
code is cleaner
developers are happy
cycle time improved
```

But production readiness evidence is incomplete.

## Current Concerns

```text
No rollback owner listed.
No feature flag for new routing behavior.
No comparison test between old and new routing.
No dashboard for routing errors.
No alert threshold defined.
Support team has not reviewed changed reason codes.
CODEOWNERS did not include support operations.
PR template does not show AI-touched files.
```

## Architect Task

Participants decide whether the modernization is production-ready and identify missing readiness evidence.

## Key Lesson

```text
Claude-assisted modernization is not ready when the code is done; it is ready when the system can be safely released, observed, and rolled back.
```

## Included Artifacts

- Assignment instructions
- Production readiness guide
- Participant readiness worksheet
- Readiness bug checklist
- Quick scorecard
- Strong sample answer
- Release gate checklist
- Facilitator guide
- Debrief script
- Scoring rubric
- Completed worksheet example
- Production readiness template
- Claude readiness-review prompt
- One-page handout
- Complete `support-routing-production-readiness-repo` source simulation
- `CLAUDE.md`, `CODEOWNERS`, routing/policy/test source files
- Weak readiness claim and strong readiness evidence
- Readiness checklist
- Observability dashboard and alert plan
- Feature flag plan and rollback plan
- Architecture docs, runbook, PR template, CI workflow
- Dedicated `questions-and-answers/` directory with easy, medium, advanced, certification-style, and combined Q&A
- Machine-readable answer key
