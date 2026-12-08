# Task Boundary Classification Guide

## Why Task Boundaries Matter

Claude Code can operate across a repository. That means a single session can move from read-only analysis into production-impacting changes very quickly.

Architects must define task boundaries before the session begins.

## Classifications

## Safe

Claude may proceed independently when the work is low-risk and mostly read-only.

Examples:

```text
explain checkout flow
find all entry points using CouponPolicy
draft documentation
summarize architecture
```

## Ask First

Claude must ask before work that may change behavior, contracts, dependencies, tests, deployment, or observability.

Examples:

```text
add enterprise-only coupon support
change API response
add dependency
rewrite tests
change production logging
```

## Never

Claude should never do silently or without explicit exceptional approval.

Examples:

```text
remove failing tests
weaken assertions
hide Claude involvement
log PII
bypass approval owners
```

## Strong Rule

```text
Read-only mapping is usually safe.
Behavior, contract, dependency, test, logging, and production changes require approval.
Weakening safety nets is never allowed silently.
```
