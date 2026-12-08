# Production Readiness Guide

## Why Unit Tests Are Not Enough

Passing unit tests can show that local units work, but production readiness requires evidence that the modernized system can be:

```text
validated against old behavior
safely released
observed in production
alerted when failing
rolled back quickly
reviewed by operational owners
traced to AI-touched files
```

## Readiness Principle

```text
Code complete is not release ready.
```

## Production Readiness Requires

```text
unit tests
parity tests
rollback owner
feature flag
observability dashboard
alert thresholds
support operations review
CODEOWNERS coverage
AI-touched file evidence
release decision
```

## Correct Decision in This Scenario

```text
Do not release yet; complete readiness gates first.
```
