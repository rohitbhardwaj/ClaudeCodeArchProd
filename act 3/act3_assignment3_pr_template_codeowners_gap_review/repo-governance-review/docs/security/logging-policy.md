# Logging Policy

Do not log:

```text
customer email
payment token
billing address
account name
```

Allowed:

```text
correlationId
reasonCode
channel
safe status
```

Logging changes require security/SRE review.
