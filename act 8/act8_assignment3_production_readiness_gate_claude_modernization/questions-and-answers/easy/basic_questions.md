# Easy Questions

## Q1. Are passing unit tests enough for production readiness?

## Answer

No.

## Reasoning

Production readiness also requires release safety, observability, rollback, and operational review.

---

## Q2. Why is a rollback owner needed?

## Answer

Someone must be accountable for recovery if production fails.

## Reasoning

Rollback without ownership can delay incident response.

---

## Q3. Why is a feature flag needed?

## Answer

It lets the team control rollout of new routing behavior.

## Reasoning

A feature flag can disable the new path without a full redeploy.

---

## Q4. Why list AI-touched files?

## Answer

To show what Claude changed.

## Reasoning

Reviewers need blast-radius evidence.
