# Medium Questions

## Q1. Why is shallow testing a bad signal?

## Answer

It may only prove the happy path.

## Reasoning

Good tests include failure paths, edge cases, and regression scenarios.

---

## Q2. Why measure review rework?

## Answer

It shows whether Claude-assisted PRs are creating reviewer burden.

## Reasoning

Faster first drafts are not useful if review cycles increase.

---

## Q3. Why measure dependency safety?

## Answer

Dependencies introduce supply-chain, license, and vulnerability risks.

## Reasoning

Unreviewed dependencies can create enterprise security issues.

---

## Q4. Why measure maintainability?

## Answer

Claude can produce code that works but violates architecture.

## Reasoning

Right-layer changes are more maintainable than wrong-layer patches.
