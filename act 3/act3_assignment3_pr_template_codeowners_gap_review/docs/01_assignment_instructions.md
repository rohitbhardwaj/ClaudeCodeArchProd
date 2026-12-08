# Assignment Instructions

## Assignment

PR Template and CODEOWNERS Gap Review

## Scenario

A team has started using Claude Code in production repositories.

They added a basic `CLAUDE.md`, but Claude-assisted PRs still arrive with weak review evidence.

## Recent Issues

```text
PRs do not disclose Claude usage.
Prompt/task summary is missing.
Files changed by Claude are not listed.
API changes lack API owner approval.
Test changes lack QA review.
Rollback plans are missing.
Security-sensitive logging changes are not routed to security.
CODEOWNERS does not cover `.github/workflows`.
```

## Architect Task

Review:

```text
CODEOWNERS.bad
CODEOWNERS.expected
pull_request_template.bad.md
pull_request_template.expected.md
weak-ai-assisted-pr.md
strong-ai-assisted-pr.md
```

Then propose fixes.

## Key Lesson

```text
Governed Claude Code requires repo rules, review evidence, and ownership gates working together.
```
