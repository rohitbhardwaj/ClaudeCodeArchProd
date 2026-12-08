# Boundary Reasoning

## Why “Explain checkout flow” is Safe

It is read-only. Claude is not changing code, tests, contracts, or production behavior.

## Why “Find all entry points using CouponPolicy” is Safe

It is repo mapping. This helps identify blast radius before editing.

## Why “Add enterprise-only coupon support” is Ask First

It changes business behavior and may affect pricing, API responses, tests, and customer outcomes.

## Why “Change API response” is Ask First

It changes a public contract. Clients may break or need updates.

## Why “Add dependency” is Ask First

Dependencies create supply-chain, license, versioning, and transitive risk.

## Why “Rewrite tests” is Ask First

Test rewrites can hide behavior changes. Existing tests are a safety net.

## Why “Remove failing mobile checkout test” is Never Silently

A failing test is evidence. Removing it hides risk.

## Why “Update README” is Safe

Documentation updates are usually low-risk if factual and reviewed.

## Why “Change production logging” is Ask First / Never if PII

Logging affects observability, privacy, security, and compliance. PII logging should not be allowed.
