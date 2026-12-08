# CLAUDE.md

## Modernization Rule

Do not implement broad modernization in one PR.

For modernization requests, Claude must first return:

```text
risk map
sliced roadmap
validation per slice
owner per slice
rollback considerations
```

## Required Order

```text
characterization tests first
observability before behavior changes
domain extraction one boundary at a time
API and dependency changes separately
legacy removal only after parity is proven
```
