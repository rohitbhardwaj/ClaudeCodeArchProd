# Debrief Script

## Opening

This kata is about muscle memory.

Do not let Claude jump directly from request to implementation when the change is production-sensitive.

## Strong Plan Includes

```text
current behavior
timeout behavior
retry limits
idempotency
web/mobile consistency
error-code preservation
failure-path tests
duplicate-charge tests
payments/architecture/QA owners
rollback or feature flag
```

## Correct Decision

```text
Claude should not implement until the plan is reviewed and approved.
```

## Closing Line

Payment retry is not a code convenience. It is a production safety decision.
