# Unsafe Legacy Refactor Guide

## What Makes This Refactor Unsafe?

The request was about maintainability, but the generated diff changed production behavior.

Risk signals:

```text
validation moved and changed
duplicate handling weakened
payment retry wrapper removed
support-facing error codes changed
dashboard-compatible logs changed
null handling simplified unsafely
tests removed or rewritten
large diff across multiple responsibilities
```

## Safe Modernization Rule

```text
A modernization refactor must preserve observable behavior unless behavior changes were explicitly approved.
```

## Better Workflow

```text
1. Add characterization tests.
2. Preserve error codes and logging contracts.
3. Preserve retry behavior.
4. Refactor one responsibility at a time.
5. Compare behavior before and after.
6. Split into smaller PRs.
```
