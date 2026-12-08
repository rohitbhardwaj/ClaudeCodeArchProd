# Evaluation Scorecard Guide

## Why a Scorecard Is Needed

Speed is useful, but speed alone can hide risk.

A team can be faster while also creating:

```text
more review rework
more incidents
scope drift
shallow tests
security findings
unreviewed dependencies
missing rollback
wrong-layer patches
```

## Strong Evaluation Principle

```text
Measure governed outcomes, not just developer activity.
```

## Scorecard Must Balance

```text
speed
correctness
scope control
test quality
review rework
security/compliance
dependency safety
rollback readiness
maintainability
incident learning
```

## Bad Measurement

```text
Claude generated many lines of code.
Developers feel faster.
PR count increased.
```

These can be useful signals, but they do not prove governed success.

## Good Measurement

```text
Cycle time improved without increased incidents.
Diffs match approved plans.
Failure and edge tests are added.
Security findings do not increase.
Rollback evidence is complete.
Lessons are encoded into controls.
```
