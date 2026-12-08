# Easy Questions

## Q1. Why is the big-bang PR risky?

## Answer

It changes too many areas at once.

## Reasoning

Large modernization PRs are hard to review, test, debug, and roll back.

---

## Q2. What should usually be first?

## Answer

Characterization tests.

## Reasoning

They protect existing behavior before change.

---

## Q3. What should usually be last?

## Answer

Removing legacy code.

## Reasoning

Legacy code should be removed only after parity is proven.

---

## Q4. Why add observability early?

## Answer

To measure current behavior before changing it.

## Reasoning

You need baseline signals to detect regressions.
