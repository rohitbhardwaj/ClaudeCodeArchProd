# Architecture Boundaries

## CancellationReason

Owns reason-code enum.

## RefundPolicy

Owns refund behavior and must not be changed for reason-code-only PRs.

## CancellationLogger

Owns safe logging format and must not log PII.

## API Contract

Public enum values require API owner review.
