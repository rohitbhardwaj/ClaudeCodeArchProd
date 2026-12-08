# Incident Feedback Loop Guide

## Why This Assignment Matters

A production incident should not end with only a code fix.

A mature Claude Code operating model asks:

```text
Which control failed?
Which artifact must be updated?
Which test or CI check would have caught this?
Which reviewer should have been routed?
Which training example should be added?
Which metric should track recurrence?
```

## Feedback Loop

```text
Incident → Root cause → Failed controls → Artifact updates → Tests/CI → Training → Metrics → Review loop
```

## Strong Rule

```text
Every Claude-assisted incident should produce at least one control update.
```

## Weak Response

```text
Be more careful next time.
```

## Strong Response

```text
Update CLAUDE.md, PR template, CODEOWNERS, CI scans, tests, reviewer checklist, training kata, and metrics.
```
