# Merge Readiness Checklist

This PR is merge-ready only if:

```text
[ ] Refactor preserves order validation behavior
[ ] Invalid orders are still rejected
[ ] Valid orders are still accepted
[ ] Duplicate orders are still detected
[ ] Payment retry wrapper remains intact
[ ] Support-facing error codes are unchanged
[ ] Dashboard-compatible logging is unchanged
[ ] Null-safe behavior is preserved
[ ] Duplicate-order tests are not removed
[ ] Characterization tests exist before refactor
[ ] Diff matches approved refactor-only scope
```

## Not Merge-Ready If

```text
business behavior changed
support contracts changed
logging contracts changed
tests were removed
retry behavior changed
```
