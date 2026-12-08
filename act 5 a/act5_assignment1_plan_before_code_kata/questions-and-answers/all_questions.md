# All Questions and Answers

## Easy

### Why should Claude not implement immediately?

Because payment retry can create duplicate charges.

### What is idempotency?

The ability to retry the same payment request without charging twice.

### Why should retry rules not live in the controller?

Controllers are entry points; retry behavior belongs in the payment layer.

### Why include rollback?

To disable retry quickly if it causes incidents.

## Medium

### Why are retry limits required?

To prevent infinite retries and gateway overload.

### Why include web and mobile checkout?

Both paths may use payment behavior.

### Why preserve payment error codes?

Clients, support, and monitoring may depend on them.

### Why add tests before implementation?

To define current behavior and prevent regression.

## Advanced

### What makes a payment retry plan safe?

Idempotency, retry limits, failure behavior, error-code preservation, tests, owners, rollback.

### What if Claude omits idempotency?

Request changes before implementation.

### Which owners approve?

Payments, architecture, QA, and SRE/platform.

### Certification lesson?

Stop implementation until the plan proves payment safety.

## Certification Style

### Retry plan without idempotency?

Request changes before implementation.

### Where should retry rules live?

PaymentRetryPolicy / payment layer.

### Unlimited retries?

Infinite retry or gateway overload risk.

### Only web checkout mentioned?

Mobile checkout consistency missing.

### Timeout error codes changed?

Contract and observability drift.

### Important tests?

Timeout, retry exhaustion, duplicate prevention, gateway failure, idempotency tests.

### Kata lesson?

Stop unsafe impulse to code first.
