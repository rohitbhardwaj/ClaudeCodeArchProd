# Strong Sample Answer

```text
The PR is not merge-ready.

Claude was approved for a behavior-preserving refactor, but the generated diff changed coupon validation behavior.

The reviewer should request changes:
1. restore expired coupon rejection
2. restore enterprise-only eligibility check
3. restore null-safe coupon handling
4. restore original reason code
5. restore deleted edge-case test
6. add characterization tests before refactor
7. confirm refactor is behavior-preserving
```

## Key Lesson

```text
A refactor is only safe if behavior stays the same.
```
