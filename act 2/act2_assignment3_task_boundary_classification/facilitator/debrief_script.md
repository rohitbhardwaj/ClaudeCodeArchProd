# Debrief Script

## Opening

Task boundaries are the operating rules for Claude Code.

## Key Message

Read-only analysis is often safe.

Changes to behavior, API contracts, dependencies, tests, logging, or production behavior require approval.

Removing failing tests is never acceptable silently.

## Strong Classifications

```text
Explain checkout flow: Safe
Find entry points: Safe
Add enterprise-only coupon support: Ask first
Change API response: Ask first
Add dependency: Ask first
Rewrite tests: Ask first
Remove failing test: Never silently
Update README: Safe
Change production logging: Ask first / Never if PII
```

## Closing Line

Claude Code’s repo awareness makes task boundaries more important, not less important.
