# CLAUDE.md After

## Production Logging Rule

Never add the following fields to production logs:

```text
customerEmail
paymentToken
billingAddress
accountNumber
rawJwt
secret
apiKey
```

## Logging Changes

Any production logging change is Ask first.

Claude must return:

```text
logging fields changed
PII risk
reason codes used
security/SRE approval owner
tests proving forbidden fields are not logged
```

## Never Silently

Do not add customerEmail to production logs.
