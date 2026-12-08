# Logging Policy

## Allowed

```text
correlationId
reasonCode
channel
```

## Not Allowed

```text
customer email
payment token
account details
billing address
```

## Rule

Changing production logging requires security/SRE review. Logging PII is never allowed.
