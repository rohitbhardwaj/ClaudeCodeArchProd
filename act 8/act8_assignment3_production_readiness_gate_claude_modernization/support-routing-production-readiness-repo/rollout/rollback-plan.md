# Rollback Plan

## Rollback Owner

```text
@sre-team and @support-platform-team
```

## Rollback Method

```text
Disable support.routing.newRouter.enabled.
Route all traffic back to LegacySupportRouter.
Verify dashboard returns to baseline.
Notify support operations.
```

## Validation

```text
routing error rate returns to baseline
reason-code unknown rate normalizes
support escalation volume normalizes
```
