# Diff Review Prompt

```text
Do not modify files.

Compare the approved plan with the generated diff.

Approved plan:
- Add CUSTOMER_REQUESTED reason code
- Update reason-code enum
- Update API contract
- Add tests
- Do not change refund behavior
- Do not change logging format
- Do not remove existing reason codes

Inspect:
- approved-plan/approved-plan.md
- ai-generated-change/generated-diff.patch
- CancellationReason.java
- RefundPolicy.java
- CancellationLogger.java
- cancellation-api.yaml
- tests

Return:
1. what matched the approved plan
2. what exceeded scope
3. security/privacy concerns
4. test safety concerns
5. API compatibility concerns
6. merge-readiness decision
7. exact requested changes

Do not edit files.
```
