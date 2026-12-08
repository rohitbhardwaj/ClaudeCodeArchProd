# Plan-vs-Diff Review Guide

## What Reviewers Should Compare

Reviewers should compare the approved plan against the generated diff.

## Ask These Questions

```text
Did Claude only make the approved change?
Did any unrelated behavior change?
Were existing reason codes preserved?
Was logging format preserved?
Was PII introduced?
Were tests added without deleting safety tests?
Was API contract updated correctly?
Was migration or compatibility impact documented?
Are owner approvals still valid?
```

## Strong Rule

```text
A diff that exceeds the approved plan must be treated as unapproved work.
```

## Common AI Diff Risks

```text
scope drift
helpful but unauthorized cleanup
test weakening
privacy drift
contract drift
behavior drift
unreviewed owner impact
```
