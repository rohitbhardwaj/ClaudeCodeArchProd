# Payment Architecture Boundaries

## Controllers

Entry points only.

## CheckoutService

Coordinates checkout flow.

## PaymentService

Coordinates payment behavior.

## PaymentRetryPolicy

Owns retry rules.

## IdempotencyKeyProvider

Owns idempotency key generation.

## PaymentGatewayClient

Owns gateway interaction.
