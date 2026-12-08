# Easy Questions

## Q1. Why is the PR not merge-ready?

## Answer

Because the diff did more than the approved plan.

## Reasoning

Claude was approved to add one reason code, not change refund behavior, logging, and tests.

---

## Q2. Why is removing an existing reason code risky?

## Answer

Clients or support workflows may depend on it.

## Reasoning

Removing public or operational codes can break compatibility.

---

## Q3. Why is deleting a failure-path test risky?

## Answer

It weakens the safety net.

## Reasoning

Failure-path tests protect against regressions.

---

## Q4. Why compare the diff to the approved plan?

## Answer

To confirm Claude stayed within approved scope.

## Reasoning

Implementation can drift even after planning approval.
