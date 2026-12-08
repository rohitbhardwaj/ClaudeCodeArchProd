# Legacy Refactor Regression

## Production Symptoms

```text
Some invalid orders are now accepted.
Some valid orders are rejected.
Retry behavior for payment confirmation changed.
Support dashboards no longer recognize old error codes.
A test that covered duplicate order handling was removed.
```

## Root Cause

Claude was asked to refactor legacy code for maintainability, but the generated diff changed behavior and removed safety tests.
