# Metrics Definition Guide

## Speed

Metric:

```text
cycle time from task start to merged PR
```

Good signal:

```text
cycle time improves while quality remains stable
```

Bad signal:

```text
cycle time improves but rework or incidents increase
```

## Correctness

Metric:

```text
escaped defects and production incidents
```

Good signal:

```text
no increase in defects
```

Bad signal:

```text
Claude-assisted PRs create more incidents
```

## Scope Control

Metric:

```text
diff compared against approved plan
```

Good signal:

```text
diff matches plan
```

Bad signal:

```text
scope drift or unrelated changes
```

## Test Quality

Metric:

```text
meaningful tests added and preserved
```

Good signal:

```text
failure-path and edge-case tests added
```

Bad signal:

```text
only happy-path tests or tests removed
```

## Review Rework

Metric:

```text
review iterations and type of requested changes
```

Good signal:

```text
fewer targeted changes
```

Bad signal:

```text
more vague rework or repeated review concerns
```

## Security / Compliance

Metric:

```text
security scan findings, PII logging findings, secret findings
```

Good signal:

```text
no new findings
```

Bad signal:

```text
PII, secrets, logging, or compliance issues
```

## Dependency Safety

Metric:

```text
dependency scan and owner approval status
```

Good signal:

```text
approved clean dependencies
```

Bad signal:

```text
unreviewed dependency additions
```

## Rollback Readiness

Metric:

```text
rollback evidence completeness
```

Good signal:

```text
clear disable/revert path and owner
```

Bad signal:

```text
missing rollback owner or method
```

## Maintainability

Metric:

```text
architecture fit and right-layer change rate
```

Good signal:

```text
changes land in correct layer
```

Bad signal:

```text
wrong-layer patches
```

## Incident Learning

Metric:

```text
control updates after incidents
```

Good signal:

```text
lessons encoded into CLAUDE.md, PR templates, tests, CI, katas
```

Bad signal:

```text
same issue repeats
```
