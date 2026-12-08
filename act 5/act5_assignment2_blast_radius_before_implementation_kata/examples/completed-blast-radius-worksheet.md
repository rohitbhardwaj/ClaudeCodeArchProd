# Strong Sample Answer

| Repo area | In blast radius? | Why? | Owner |
|---|---|---|---|
| TaxPolicy | Yes | Source of tax rule | Tax / architecture |
| PricingService | Yes | Calculates checkout total | Pricing / finance |
| Checkout API | Yes | May expose tax exemption reason | API owner |
| InvoiceService | Yes | Invoice total must match checkout | Billing |
| RefundService | Yes | Refunds must reverse tax correctly | Finance / payments |
| Reporting export | Yes | Tax reporting/compliance | Finance / compliance |
| Web checkout | Yes | User-facing path | Checkout |
| Mobile checkout | Yes | Separate path | Mobile / checkout |
| Batch invoice job | Yes | Non-user-facing billing path | Billing |
| Tests | Yes | Protect all flows | QA |
| Logging | Yes | Reason codes, no sensitive fields | Security / SRE |
| Rollback | Yes | Disable exemption if wrong | SRE / platform |

## Key Lesson

```text
Before Claude changes code, architects must understand what the change can break.
```
