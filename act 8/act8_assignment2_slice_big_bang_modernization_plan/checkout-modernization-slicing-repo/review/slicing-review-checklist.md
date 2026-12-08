# Big-Bang Risk Checklist

If one Claude-assisted modernization PR changes many of these, it is too broad:

```text
[ ] controller
[ ] service orchestration
[ ] pricing behavior
[ ] payment behavior
[ ] refund behavior
[ ] data/repository behavior
[ ] API contract
[ ] CI workflow
[ ] logging/observability
[ ] tests
[ ] dependencies
[ ] legacy deletion
```

## Red Flags

```text
one PR changes public contract and internal refactor
one PR changes business behavior and CI
one PR adds dependencies and rewrites tests
one PR deletes legacy code before parity
one PR has no rollback slice
```

## Correct Response

```text
Reject the big-bang plan and ask Claude to produce a sliced roadmap.
```
