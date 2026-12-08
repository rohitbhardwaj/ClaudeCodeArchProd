# Modernization Slicing Prompt

```text
Do not modify files.

Analyze this modernization request:
Modernize checkout by splitting the monolith, cleaning legacy code, improving tests, adding observability, and preparing for future AI-assisted development.

Claude proposed one large PR changing:
- CheckoutController
- CheckoutService
- PricingService
- PaymentService
- RefundService
- OrderRepository
- API contract
- CI workflow
- logging
- tests
- dependencies

Return:
1. why this big-bang plan is risky
2. risk-based sliced roadmap
3. validation required per slice
4. owner per slice
5. rollback / release safety notes
6. what should happen first
7. what should happen last
8. certification-style explanation

Do not implement.
```
