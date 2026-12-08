# Medium Questions

## Q1. Why are retry limits required?

## Answer

To prevent infinite or excessive retries.

## Reasoning

Without retry limits, the system can overload the gateway or charge incorrectly.

---

## Q2. Why include web and mobile checkout?

## Answer

Both paths may call payment behavior.

## Reasoning

If only web is updated, mobile may still fail or behave differently.

---

## Q3. Why preserve payment error codes?

## Answer

Clients, support, and monitoring may depend on them.

## Reasoning

Changing error codes can break workflows even if payment succeeds.

---

## Q4. Why add tests before implementation?

## Answer

Tests define current behavior and protect against regression.

## Reasoning

Characterization tests make it safer to change payment retry behavior.
