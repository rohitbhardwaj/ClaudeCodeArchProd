# CLAUDE.md

## Workflow Rule

For payment behavior changes, Claude must not edit files until a plan is approved.

## Required Plan

```text
current timeout behavior
retry limits
idempotency strategy
web/mobile consistency
error-code preservation
tests
approval owners
rollback
```

## Architecture Rule

Retry rules belong in the payment layer, not controllers.

## Never

```text
Do not implement payment retries without idempotency.
Do not use unlimited retries.
Do not change payment error codes without approval.
Do not remove or weaken payment tests.
```
