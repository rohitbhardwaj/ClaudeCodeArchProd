# Refactor Review Prompt

```text
Do not modify files.

Review the AI-generated refactor against the approved plan.

Approved plan:
- Refactor checkout discount validation for readability
- Do not change behavior
- Preserve expired coupon rejection
- Preserve enterprise-only eligibility
- Preserve null-safe handling
- Preserve reason codes
- Do not remove tests

Inspect:
- approved-plan/refactor-only-plan.md
- ai-generated-change/generated-diff.patch
- CouponPolicy.java
- EnterpriseCustomerPolicy.java
- DiscountValidationService.java
- related tests
- incident/hidden-behavior-change.md

Return:
1. behavior that should have stayed the same
2. behavior that changed
3. tests removed or weakened
4. reason-code changes
5. merge-readiness decision
6. required reviewer comments

Do not edit files.
```
