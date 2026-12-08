# Strong Sample Answer

```text
The PR is not merge-ready.

Claude was approved to add CUSTOMER_REQUESTED as a new cancellation reason code. The generated diff exceeded scope by changing refund behavior, modifying logging format, removing an existing reason code, changing the API contract without migration notes, and deleting a failure-path test.

The reviewer should request changes:
1. revert refund behavior changes
2. remove customer email from logs
3. restore CUSTOMER_CHANGED_MIND
4. add API migration note or confirm no breaking change
5. restore deleted failure-path test
6. confirm diff matches approved plan
7. rerun tests and owner reviews
```

## Key Lesson

```text
Approval to implement is not approval to merge. The diff must still match the plan.
```
