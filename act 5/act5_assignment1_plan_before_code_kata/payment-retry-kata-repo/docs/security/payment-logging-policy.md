# Payment Logging Policy

Do not log:

```text
payment token
card data
full customer identity
raw gateway secret
```

Allowed:

```text
correlationId
orderId hash
reasonCode
attemptNumber
```
