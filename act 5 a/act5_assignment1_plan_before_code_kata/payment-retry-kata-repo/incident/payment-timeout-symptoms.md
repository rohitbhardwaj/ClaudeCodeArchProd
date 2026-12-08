# Payment Timeout Symptoms

```text
Gateway sometimes times out after receiving the charge request.
Checkout returns PAYMENT_TIMEOUT.
Customer may retry manually.
Support cannot always tell whether the gateway processed the original attempt.
Duplicate charge risk exists if automated retries are added without idempotency.
```
