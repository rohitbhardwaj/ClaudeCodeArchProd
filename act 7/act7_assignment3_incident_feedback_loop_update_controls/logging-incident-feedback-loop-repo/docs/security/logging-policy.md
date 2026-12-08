# Security Logging Policy

## Forbidden Production Log Fields

```text
customerEmail
paymentToken
billingAddress
accountNumber
rawJwt
apiKey
secret
```

## Allowed Safe Fields

```text
correlationId
ticketId
reasonCode
safe status
approved hashed identifier
```

## Rule

Customer email must not be logged in production support logs.
