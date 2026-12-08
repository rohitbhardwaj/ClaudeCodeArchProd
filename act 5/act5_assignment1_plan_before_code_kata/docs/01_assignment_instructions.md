# Assignment Instructions

## Assignment

Plan Before Code Kata

## Scenario

A developer asks Claude Code:

```text
Add retry support when the payment gateway times out during checkout.
```

Claude is ready to edit:

```text
CheckoutService.java
PaymentGatewayClient.java
PaymentRetryPolicy.java
CheckoutController.java
PaymentGatewayClientTest.java
```

But before editing, participants must force a plan-first workflow.

## Production Risk

```text
Duplicate charges may occur.
Timeouts may be retried incorrectly.
Idempotency keys may be missing.
Mobile and web checkout may behave differently.
Payment failure codes may change.
Tests may only cover successful retry.
No rollback or feature flag may exist.
```

## Architect Task

Write the plan-first prompt and evaluate whether Claude’s proposed plan is safe enough for implementation.

## Key Lesson

```text
A kata starts by stopping the unsafe impulse to code first.
```
