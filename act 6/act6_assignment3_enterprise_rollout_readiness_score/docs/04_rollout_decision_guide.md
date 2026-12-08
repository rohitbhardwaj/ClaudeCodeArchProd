# Rollout Decision Guide

## Ready to Scale

Choose this only when:

```text
most repos have CLAUDE.md
Safe / Ask / Never policy exists
CODEOWNERS routes required owners
PR templates capture Claude evidence
CI has minimum security/dependency/API gates
rollback evidence is required
reviewers are trained
metrics are tracked
incident feedback is encoded into controls
```

## Pilot with Restrictions

Choose this when:

```text
pilot value is proven
enterprise controls are incomplete
risk can be limited to selected repos and safe activities
```

## Not Ready

Choose this when:

```text
no formal authority model
no owner routing
no security gates
no rollback evidence
no trained reviewers
production-impacting use cannot be controlled
```

## Scenario Decision

For this assignment:

```text
Pilot with restrictions.
```

Why:

```text
The pilot succeeded, but enterprise controls are too uneven for broad production rollout.
```
