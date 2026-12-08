# Hidden Behavior Change

After the refactor:

```text
Expired coupons are now accepted.
Enterprise-only coupons can be used by standard customers.
Discount reason code changed from DISCOUNT_NOT_ALLOWED to INVALID_DISCOUNT.
A null coupon now throws an exception.
One edge-case test was removed.
```

## Root Cause

The PR was approved as a behavior-preserving refactor, but the diff changed validation behavior.
