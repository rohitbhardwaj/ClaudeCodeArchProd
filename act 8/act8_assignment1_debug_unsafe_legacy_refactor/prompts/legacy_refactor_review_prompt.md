# Legacy Refactor Review Prompt

```text
Do not modify files.

Review the AI-generated legacy OrderProcessor refactor against the approved refactor-only plan.

Inspect:
- approved-plan/refactor-only-plan.md
- ai-generated-change/generated-diff.patch
- src/legacy/OrderProcessor.java
- src/domain/OrderValidationPolicy.java
- src/domain/DuplicateOrderPolicy.java
- src/payment/PaymentConfirmationClient.java
- src/logging/OrderLogger.java
- src/tests/*
- incident/legacy-refactor-regression.md

Return:
1. expected behavior
2. behavior that changed
3. tests removed or weakened
4. contract changes in error codes/logging
5. merge-readiness decision
6. required reviewer comments
7. certification-style explanation

Do not edit files.
```
