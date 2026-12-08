# Act 5 Assignment 1 — Plan Before Code Kata

## Theme

A kata starts by stopping the unsafe impulse to code first.

## Scenario

A developer asks Claude Code:

```text
Add retry support when the payment gateway times out during checkout.
```

Claude is ready to edit:

```text
CheckoutService.java
PaymentGatewayClient.java
PaymentRetryPolicy.java
CheckoutController.java
PaymentGatewayClientTest.java
```

But before editing, participants must force a plan-first workflow.

## Production Risk

```text
Duplicate charges may occur.
Timeouts may be retried incorrectly.
Idempotency keys may be missing.
Mobile and web checkout may behave differently.
Payment failure codes may change.
Tests may only cover successful retry.
No rollback or feature flag may exist.
```

## Architect Task

Participants write the plan-first prompt and evaluate whether Claude’s proposed plan is safe enough for implementation.

## Key Lesson

```text
A kata starts by stopping the unsafe impulse to code first.
```

## Included Artifacts

- Assignment instructions
- Plan-before-code kata guide
- Participant worksheet
- Bug/risk checklist
- Strong sample answer
- Expected plan
- Plan evaluation checklist
- Facilitator guide
- Debrief script
- Scoring rubric
- Completed worksheet example
- Bad prompt and plan-first prompt
- One-page handout
- Complete `payment-retry-kata-repo` source simulation
- `CLAUDE.md`, `CODEOWNERS`, source files, tests, docs, incident notes, PR template, CI workflow
- Dedicated certification-style Q&A directory with easy, medium, advanced, and scenario questions
