# Completed Diff Review Worksheet — Strong Example

| Review area | Approved plan said | Diff actually did | Merge-ready? |
|---|---|---|---|
| Reason-code enum | Add `CUSTOMER_REQUESTED` | Added it but removed `CUSTOMER_CHANGED_MIND` | No |
| API contract | Update contract for new code | Added new enum but no migration/compatibility note | No |
| Refund behavior | Do not change | Changed late cancellation refund amount | No |
| Logging format | Do not change | Added customer email and changed format | No |
| Existing reason codes | Do not remove | Removed `CUSTOMER_CHANGED_MIND` | No |
| Tests | Add tests | Deleted failure-path test | No |
| Security/privacy | No PII | Customer email added to logs | No |
| Rollback | Keep scope small | Rollback not documented for extra changes | No |
