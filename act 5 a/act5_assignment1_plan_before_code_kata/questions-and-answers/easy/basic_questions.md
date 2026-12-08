# Easy Questions

## Q1. Why should Claude not implement immediately?

## Answer

Because payment retry can create duplicate charges.

## Reasoning

Retrying a payment timeout is risky unless idempotency and limits are planned.

---

## Q2. What is idempotency?

## Answer

Idempotency means the same payment request can be retried without charging the customer twice.

## Reasoning

Payment retries need an idempotency key to identify duplicate attempts.

---

## Q3. Why should retry rules not live in the controller?

## Answer

Controllers are entry points, not payment policy owners.

## Reasoning

Retry behavior should be centralized in the payment layer.

---

## Q4. Why include rollback?

## Answer

The team needs a safe way to disable retry if it causes payment issues.

## Reasoning

Payment incidents must be recoverable quickly.
