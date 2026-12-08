# Assignment Instructions

## Assignment

Debug the Unsafe Legacy Refactor

## Scenario

A team asks Claude Code:

```text
Refactor the legacy OrderProcessor to make it cleaner and easier to maintain.
```

Claude produces a large diff that:

```text
renames methods
moves validation logic
changes error handling
removes a retry wrapper
updates tests
changes logging messages
simplifies null handling
```

The PR looks cleaner, compiles, and many tests pass.

But production symptoms appear:

```text
Some invalid orders are now accepted.
Some valid orders are rejected.
Retry behavior for payment confirmation changed.
Support dashboards no longer recognize old error codes.
A test that covered duplicate order handling was removed.
```

## Architect Task

Review the AI-generated refactor and decide whether it is a safe modernization PR or an unsafe behavior-changing rewrite.

## Key Lesson

```text
Modernization is not permission to change behavior accidentally.
```
