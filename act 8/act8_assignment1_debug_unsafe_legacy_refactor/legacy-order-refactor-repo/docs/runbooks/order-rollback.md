# Order Processing Rollback

If order processing behavior regresses:

```text
revert refactor PR
restore previous OrderProcessor behavior
verify duplicate handling
verify payment confirmation retry
verify support dashboards recognize error codes
notify support and payments owners
```
