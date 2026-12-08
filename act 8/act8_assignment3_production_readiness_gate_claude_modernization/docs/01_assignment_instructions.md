# Assignment Instructions

## Assignment

Production Readiness Gate for Claude-Assisted Modernization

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

Decide whether the modernization is production-ready and identify missing readiness evidence.

## Key Lesson

```text
Claude-assisted modernization is not ready when the code is done; it is ready when the system can be safely released, observed, and rolled back.
```
