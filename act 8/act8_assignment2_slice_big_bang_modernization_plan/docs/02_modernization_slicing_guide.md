# Modernization Slicing Guide

## Why Big-Bang Modernization Is Risky

A single PR that changes checkout, pricing, payment, refund, data, API, CI, logging, tests, and dependencies creates too much blast radius.

Risks:

```text
hard to review
hard to test
hard to roll back
hidden behavior changes
API contract drift
unreviewed dependency risk
CI/release risk
unclear owners
unclear root cause if production breaks
```

## Slicing Principle

```text
Slice by risk and validation boundary, not by what is convenient for Claude.
```

## Safe Ordering Pattern

```text
1. Protect behavior with characterization tests.
2. Add observability around current behavior.
3. Make low-risk internal refactors.
4. Extract one domain boundary at a time.
5. Compare old/new behavior.
6. Strengthen CI gates.
7. Treat API, dependency, and CI changes as separate owner-reviewed work.
8. Remove legacy code only after parity is proven.
```

## Strong Rule

```text
Do not modernize faster than you can validate and roll back.
```
