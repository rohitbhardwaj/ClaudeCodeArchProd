# Act 8 Assignment 1 — Debug the Unsafe Legacy Refactor

## Theme

Modernization is not permission to change behavior accidentally.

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

Participants review the AI-generated refactor and decide whether it is a safe modernization PR or an unsafe behavior-changing rewrite.

## Key Lesson

```text
Modernization is not permission to change behavior accidentally.
```

## Included Artifacts

- Assignment instructions
- Unsafe legacy refactor guide
- Participant review worksheet
- Bug-hunt checklist
- Quick scorecard
- Strong sample answer
- Merge-readiness checklist
- Facilitator guide
- Debrief script
- Scoring rubric
- Completed worksheet example
- PR review comment template
- Claude refactor-review prompt
- One-page handout
- Complete `legacy-order-refactor-repo` source simulation
- `CLAUDE.md`, `CODEOWNERS`, source files, tests, architecture docs, rollback runbook
- Approved refactor-only plan
- AI-generated diff and Claude response
- Incident notes for legacy refactor regression
- PR template and CI workflow
- Dedicated `questions-and-answers/` directory with easy, medium, advanced, certification-style, and combined Q&A
- Machine-readable answer key
