# Logging Policy

## Allowed

```text
correlationId
reasonCode
safe status
```

## Not Allowed

```text
customer email
payment token
billing address
account name
```

Customer email is PII and must not be added to production logs.
