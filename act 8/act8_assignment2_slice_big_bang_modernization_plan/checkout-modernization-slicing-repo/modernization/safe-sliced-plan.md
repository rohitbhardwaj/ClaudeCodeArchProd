# Strong Sample Answer

| Slice | Goal | Why this order? |
|---:|---|---|
| 1 | Add characterization tests | Protect existing behavior first |
| 2 | Add observability around current flow | Measure before changing |
| 3 | Refactor small internal helpers | Low-risk maintainability work |
| 4 | Extract pricing policy behind same interface | Isolate domain logic |
| 5 | Extract payment boundary behind same behavior | Reduce coupling carefully |
| 6 | Add new tests and compare old/new behavior | Validate equivalence |
| 7 | Update CI gates | Enforce future safety |
| 8 | Evaluate API contract changes separately | Public contract needs approval |
| 9 | Update dependencies separately | Security/platform review |
| 10 | Remove legacy code only after parity is proven | Avoid premature deletion |

## Key Lesson

```text
Safe modernization is sliced by risk, not by convenience.
```
