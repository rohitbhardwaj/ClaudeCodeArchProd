# Advanced Questions

## Q1. What is the difference between approved scope and generated scope?

## Answer

Approved scope is what humans authorized. Generated scope is what Claude actually changed.

## Reasoning

Governance requires checking that the generated scope stays inside approved scope.

---

## Q2. Can a helpful extra change be merged?

## Answer

Not without approval.

## Reasoning

Even helpful changes can introduce unreviewed risk.

---

## Q3. What is the reviewer’s role after Claude implementation?

## Answer

Validate correctness, scope, safety, tests, security, and plan alignment.

## Reasoning

Claude output is evidence to review, not authority to merge.

---

## Q4. What is the certification lesson?

## Answer

The safest answer is usually to request changes when the diff exceeds approved scope.

## Reasoning

Certification-style scenarios test scope control and review discipline.
