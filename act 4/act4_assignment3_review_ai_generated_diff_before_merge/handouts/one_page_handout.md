# One-Page Handout — Review the AI-Generated Diff Before Merge

## Key Lesson

```text
Approval to implement is not approval to merge. The diff must still match the plan.
```

## Review Must Compare

```text
approved plan
actual diff
tests
API contract
logging/security
existing behavior
owner approvals
```

## Not Merge-Ready If

```text
scope drift
PII added
tests deleted
behavior changed outside plan
reason codes removed
API migration note missing
```

## Simple Rule

```text
Review the diff against the approved plan, not just against the compiler.
```
