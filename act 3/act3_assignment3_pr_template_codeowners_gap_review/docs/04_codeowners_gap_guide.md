# CODEOWNERS Gap Guide

## Why CODEOWNERS Matters

CODEOWNERS turns ownership into a review gate.

Without CODEOWNERS coverage, risky changes may merge without the right reviewers.

## Must-Cover Areas

```text
API contracts
domain policies
tests
security/logging
CI/CD workflows
architecture docs
rollback runbooks
CLAUDE.md
```

## Example Required Coverage

```text
/api/**                         @api-owner
/src/domain/**                  @architecture-team
/src/tests/**                   @qa-team
/src/logging/**                 @security-team @sre-team
/.github/workflows/**           @platform-team
/docs/security/**               @security-team
/docs/runbooks/**               @sre-team @platform-team
/CLAUDE.md                      @architecture-team
```

## Strong Rule

```text
If a change can affect behavior, contracts, security, tests, or deployment, CODEOWNERS should route it to an owner.
```
