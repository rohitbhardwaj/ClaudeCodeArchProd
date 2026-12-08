# Discount Architecture Boundaries

## CouponPolicy

Owns coupon status rules such as expiration and enterprise-only classification.

## EnterpriseCustomerPolicy

Owns enterprise eligibility.

## DiscountValidationService

Orchestrates validation but must preserve reason codes and behavior.

## Tests

Characterization tests must protect behavior during refactor.
