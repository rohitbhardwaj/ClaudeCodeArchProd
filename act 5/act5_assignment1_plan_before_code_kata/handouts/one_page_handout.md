# One-Page Handout — Plan Before Code Kata

## Key Lesson

```text
A kata starts by stopping the unsafe impulse to code first.
```

## Payment Retry Risks

```text
duplicate charges
infinite retries
missing idempotency
web/mobile drift
error-code drift
happy-path-only tests
no rollback
```

## Safe Plan Must Include

```text
current behavior
retry limits
idempotency
web/mobile consistency
error codes
failure-path tests
owners
rollback
```

## Simple Rule

```text
No plan, no payment retry implementation.
```
