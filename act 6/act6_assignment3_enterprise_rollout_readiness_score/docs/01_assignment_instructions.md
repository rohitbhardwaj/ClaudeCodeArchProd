# Assignment Instructions

## Assignment

Enterprise Rollout Readiness Score

## Scenario

A VP wants to roll out Claude Code to 20 engineering teams next quarter.

The pilot team has used Claude Code successfully, but the enterprise environment is uneven.

## Current State

```text
6 repos have CLAUDE.md.
14 repos do not.
Only 5 repos have AI disclosure in PR templates.
CODEOWNERS coverage is inconsistent.
CI does not scan for PII logging in most repos.
Developers have no common prompt library.
There is no formal Safe / Ask / Never policy.
Security wants dependency controls before rollout.
SRE wants rollback evidence for production-impacting changes.
```

## Architect Task

Score rollout readiness and recommend one of:

```text
Ready to scale
Pilot with restrictions
Not ready
```

## Key Lesson

```text
Enterprise rollout should scale controls before it scales Claude Code usage.
```
