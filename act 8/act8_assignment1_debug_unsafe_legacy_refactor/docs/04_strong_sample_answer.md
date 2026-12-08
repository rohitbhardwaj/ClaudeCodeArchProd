# Strong Sample Answer

```text
The PR is not merge-ready.

Claude was asked to refactor legacy code for maintainability, but the diff changed order validation, duplicate handling, retry behavior, error codes, logging, and tests.

The reviewer should request changes:
1. restore validation behavior
2. restore duplicate order handling
3. restore payment retry wrapper
4. preserve support-facing error codes
5. preserve dashboard-compatible logging
6. restore deleted duplicate-order test
7. add characterization tests before refactor
8. split modernization into smaller PRs
```

## Key Lesson

```text
Modernization is not permission to change behavior accidentally.
```
