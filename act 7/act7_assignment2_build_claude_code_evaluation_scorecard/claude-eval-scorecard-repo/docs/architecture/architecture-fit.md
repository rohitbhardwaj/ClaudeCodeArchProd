# Architecture Fit

Maintainability should evaluate whether Claude changes landed in the right layer.

Good:

```text
domain rules in domain policy
API changes in API layer
logging changes in logging layer
tests cover the changed behavior
```

Bad:

```text
business rules in controllers
wrong-layer patches
duplicate logic
unowned dependencies
```
