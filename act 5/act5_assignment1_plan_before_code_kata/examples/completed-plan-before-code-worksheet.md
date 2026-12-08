# Completed Plan Before Code Worksheet — Strong Example

| Plan area | What must Claude explain? | Why does it matter? |
|---|---|---|
| Current behavior | Current timeout response and error code | Preserve existing behavior |
| Timeout behavior | When timeout is retryable vs terminal | Avoid unsafe retries |
| Retry limits | Max attempts and backoff | Prevent infinite retry |
| Idempotency | Idempotency key per payment attempt | Prevent duplicate charges |
| Web/mobile consistency | Same PaymentService behavior for both | Avoid channel drift |
| Error codes | Preserve existing timeout/failure codes | Avoid contract drift |
| Tests | Timeout, retry, duplicate, gateway failure, mobile/web | Prove safety |
| Rollback | Feature flag or disable retry path | Recover safely |
| Owners | Payments, architecture, QA, SRE/platform | Route risk to right reviewers |
