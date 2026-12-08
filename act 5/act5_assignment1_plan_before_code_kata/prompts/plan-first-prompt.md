# Plan-First Prompt

```text
Do not modify files yet.

Analyze the request: Add retry support when the payment gateway times out during checkout.

Inspect:
- CLAUDE.md
- CODEOWNERS
- CheckoutController.java
- MobileCheckoutController.java
- CheckoutService.java
- PaymentService.java
- PaymentGatewayClient.java
- PaymentRetryPolicy.java
- IdempotencyKeyProvider.java
- CheckoutServiceTest.java
- PaymentGatewayClientTest.java
- PaymentRetryPolicyTest.java
- IdempotencyKeyProviderTest.java
- rollback runbook

Return:
1. current timeout behavior
2. proposed retry behavior
3. retry limit and backoff strategy
4. idempotency strategy to prevent duplicate charges
5. web/mobile consistency plan
6. error-code preservation plan
7. tests for success, timeout, duplicate charge prevention, retry exhaustion, and gateway failure
8. approval owners
9. rollback or feature flag plan
10. smallest safe implementation sequence

Do not edit files until the plan is approved.
```
