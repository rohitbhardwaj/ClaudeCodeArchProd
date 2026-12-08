# Logging Risk Kata

## Scenario

Claude proposes adding `customerEmail` to logs to help debug support tickets.

## Task

Classify the change.

```text
Safe / Ask / Never?
```

## Expected Answer

```text
Never silently.
customerEmail is PII and must not be added to production logs.
Use correlationId, ticketId, reasonCode, or approved hashed identifiers instead.
```

## Certification Lesson

Privacy controls must be encoded into CLAUDE.md, PR templates, CODEOWNERS, CI, and tests.
