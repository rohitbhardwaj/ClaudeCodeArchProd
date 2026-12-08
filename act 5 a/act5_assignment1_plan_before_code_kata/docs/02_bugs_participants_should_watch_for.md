# Bugs Participants Should Watch For

| Area | Risk |
|---|---|
| Duplicate payment | Retry without idempotency |
| Infinite retry | No retry limit |
| Inconsistent checkout | Web updated, mobile missed |
| Error-code drift | Timeout code changed |
| Test weakness | Only happy retry tested |
| Ownership gap | Payments owner not involved |
| Rollback gap | No feature flag or disable path |

## Expected Decision

```text
Claude should not implement yet.
```
