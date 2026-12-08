# Release Gate Checklist

The modernization can release only when:

```text
[ ] Unit tests pass
[ ] Routing parity test compares legacy and new router
[ ] Rollback owner is listed
[ ] Feature flag exists for new routing behavior
[ ] Dashboard exists for routing errors and volume
[ ] Alert threshold is defined
[ ] Support operations reviewed reason codes
[ ] CODEOWNERS includes support operations
[ ] PR template lists AI-touched files
[ ] Release decision is documented
```

## Not Ready If

```text
only unit tests pass
rollback owner missing
no feature flag
no parity test
no dashboard or alerts
support reason codes not reviewed
ownership gaps exist
AI-touched files not listed
```
