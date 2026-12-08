# Refactor Review Guide

## What Is a Safe Refactor?

A safe refactor changes structure, naming, or readability without changing observable behavior.

## What Reviewers Must Check

```text
expired coupon behavior
enterprise-only eligibility
null handling
reason codes
edge-case tests
deleted tests
scope of change
approved plan alignment
```

## Red Flags

```text
logic simplified without characterization tests
failure paths removed
reason codes changed
null checks removed
eligibility checks weakened
tests deleted
PR says refactor but changes behavior
```

## Strong Rule

```text
Cleaner code is not automatically safer code.
```
