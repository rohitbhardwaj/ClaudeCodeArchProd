# Common Blast-Radius Misses

## Miss 1 — InvoiceService

Risk:

```text
Customer invoice does not match checkout total.
```

## Miss 2 — RefundService

Risk:

```text
Refund reverses tax incorrectly.
```

## Miss 3 — Reporting Export

Risk:

```text
Compliance report is wrong.
```

## Miss 4 — Mobile Checkout

Risk:

```text
Mobile users get different tax than web users.
```

## Miss 5 — Batch Invoice Job

Risk:

```text
Non-user-facing billing path uses old tax behavior.
```

## Miss 6 — Rollback

Risk:

```text
Incorrect tax exemption cannot be disabled quickly.
```
