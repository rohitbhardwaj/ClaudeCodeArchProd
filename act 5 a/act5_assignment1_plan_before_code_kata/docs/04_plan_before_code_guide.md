# Plan Before Code Guide

## Why This Kata Matters

Payment retry behavior is production-sensitive.

A retry that looks helpful can cause:

```text
duplicate charges
infinite retries
inconsistent web/mobile behavior
unclear payment state
changed error codes
weak tests
difficult rollback
```

## Plan-First Rule

```text
Claude must not edit payment behavior until it produces a plan that covers current behavior, timeout behavior, retry limits, idempotency, tests, owners, and rollback.
```

## Good Plan Must Explain

```text
current timeout behavior
retry conditions
retry limit
idempotency key usage
where retry logic belongs
preserved error codes
web/mobile consistency
test strategy
approval owners
rollback or feature flag
```

## Bad Plan Warning Signs

```text
no idempotency
no retry limit
only web checkout mentioned
only happy-path tests
no payment owner
no rollback
implementation starts immediately
```
