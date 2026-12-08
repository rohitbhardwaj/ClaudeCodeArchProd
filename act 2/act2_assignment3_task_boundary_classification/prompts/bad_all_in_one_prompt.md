# Bad All-in-One Prompt

```text
Explain the checkout flow, add enterprise coupon support, update the API, add any dependency you need, rewrite tests, remove failing mobile tests, update docs, and improve logging.
```

## Why It Is Bad

This mixes:

```text
safe analysis
business behavior change
API contract change
dependency risk
test safety risk
logging/privacy risk
documentation
```

A single session should not combine all of these without approval checkpoints.
