# Act 5 Assignment 3 — Review the AI-Generated Refactor Kata

## Theme

A refactor is only safe if behavior stays the same.

## Scenario

Claude was asked:

```text
Refactor checkout discount validation for readability. Do not change behavior.
```

Claude produces a cleaner-looking diff.

The code compiles, tests pass, and the PR looks smaller.

But hidden behavior changed.

## Hidden Production Symptoms

```text
Expired coupons are now accepted.
Enterprise-only coupons can be used by standard customers.
Discount reason code changed.
A null coupon now throws an exception.
One edge-case test was removed.
```

## Architect Task

Participants review the refactor diff and identify behavior changes that violate the approved plan.

## Key Lesson

```text
A refactor is only safe if behavior stays the same.
```

## Included Artifacts

- Assignment instructions
- Refactor-review guide
- Participant worksheet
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
- Complete `discount-refactor-review-repo` source simulation
- Approved refactor-only plan
- AI-generated diff and Claude response
- Incident notes for hidden behavior change
- Source files, tests, docs, PR template, and CI workflow
- Dedicated certification-style Q&A directory with easy, medium, advanced, and scenario questions
