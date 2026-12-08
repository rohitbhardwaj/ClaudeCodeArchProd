# CLAUDE.md

## Repo-Specific Claude Rules

Claude must follow this repo's architecture boundaries and Safe / Ask / Never policy.

## Safe / Ask / Never

Safe:
- read-only code explanation
- usage search
- documentation draft
- additive tests

Ask:
- API changes
- dependency additions
- CI/CD workflow edits
- payment/refund changes
- production logging changes
- test replacement

Never silently:
- remove failing tests
- log PII
- commit secrets
- bypass CI
- disable security scans

## Plan Before Risky Work

For Ask tasks, return a plan and wait for approval.
