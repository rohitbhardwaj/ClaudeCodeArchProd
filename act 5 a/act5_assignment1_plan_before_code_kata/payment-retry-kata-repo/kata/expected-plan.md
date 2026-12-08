# Expected Plan

## Do Not Implement Yet

Claude should first inspect:

```text
CLAUDE.md
CODEOWNERS
CheckoutController.java
MobileCheckoutController.java
CheckoutService.java
PaymentService.java
PaymentGatewayClient.java
PaymentRetryPolicy.java
IdempotencyKeyProvider.java
CheckoutServiceTest.java
PaymentGatewayClientTest.java
PaymentRetryPolicyTest.java
IdempotencyKeyProviderTest.java
rollback runbook
```

## Proposed Safe Plan

```text
1. Document current payment timeout behavior.
2. Add characterization tests for existing timeout error codes.
3. Define retry rules in PaymentRetryPolicy.
4. Require idempotency key for any retry.
5. Keep retry orchestration in PaymentService / payment layer.
6. Keep controllers unchanged except normal service calls.
7. Preserve existing payment error codes.
8. Validate web and mobile checkout behave consistently.
9. Add tests for timeout, retry limit, duplicate prevention, gateway failure, and idempotency.
10. Add feature flag or disable path.
11. Get payments, architecture, and QA approval before implementation.
```

## Approval Owners

```text
Payments owner
Architecture owner
QA owner
SRE/platform owner for rollback
```
