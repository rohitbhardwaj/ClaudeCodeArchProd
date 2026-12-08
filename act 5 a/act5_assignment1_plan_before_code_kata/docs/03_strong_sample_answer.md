# Strong Sample Answer

```text
Claude should not implement yet.

The plan must explain how payment timeouts are currently handled, how retries will be limited, how idempotency will prevent duplicate charges, how web and mobile checkout will remain consistent, which error codes are preserved, which failure-path tests will be added, who must approve, and how retry behavior can be disabled or rolled back.

The safest workflow is:
1. inspect CLAUDE.md, CODEOWNERS, payment gateway client, retry policy, idempotency provider, checkout services, and tests
2. return a plan before editing
3. get payments, architecture, and QA approval
4. add characterization tests first
5. implement retry policy in the payment layer, not controllers
6. preserve existing error codes
7. include rollback or feature flag
```

## Key Lesson

```text
A kata starts by stopping the unsafe impulse to code first.
```
