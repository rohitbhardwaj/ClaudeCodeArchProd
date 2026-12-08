# PII Logging Policy

Do not log:

```text
customer email
payment token
billing address
account number
secrets
```

Allowed:

```text
correlationId
reasonCode
safe status
hashed identifier where approved
```

CI should scan for obvious PII logging patterns.
