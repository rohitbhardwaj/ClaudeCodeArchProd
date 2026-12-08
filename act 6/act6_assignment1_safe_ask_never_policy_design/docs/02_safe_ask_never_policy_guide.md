# Safe / Ask / Never Policy Guide

## Safe

Safe means Claude can help without prior approval because the activity is low-risk or read-only.

Examples:

```text
explain code flow
find usages
summarize repository structure
draft additive documentation
draft additive tests
```

## Ask

Ask means Claude may help only after humans approve scope, owners, and risk.

Examples:

```text
refactor production code
change API response
add dependency
edit CI workflow
change payment/refund behavior
change production logging
replace tests
```

## Never

Never means Claude must not do the activity silently. Some items may be allowed only through an explicit security exception or formal approval path.

Examples:

```text
remove failing tests silently
log customer email for debugging
bypass CI checks
commit secrets
disable security scans
change payment logic without owner review
```

## Simple Rule

```text
Read-only is often Safe.
Behavior-changing is Ask.
Safety-net removal, PII exposure, and bypassing controls are Never silently.
```
