# All Questions and Answers

## Easy

### Why is explaining code flow Safe?

It is read-only analysis.

### Why is updating README usually Safe?

It is low-risk documentation work.

### Why is removing a failing test not Safe?

It weakens the safety net.

### Why is logging customer email Never?

Customer email is PII.

## Medium

### Why is adding a dependency Ask first?

Dependencies introduce supply-chain, license, vulnerability, and operational risk.

### Why is editing CI workflow Ask first?

CI controls tests, scans, and release gates.

### Why is changing API response Ask first?

It changes a public contract.

### Why is drafting unit tests Safe / Ask?

Additive tests are usually safe; replacing tests requires approval.

## Advanced

### Why is Safe / Ask / Never an enterprise control?

It defines authority boundaries across teams.

### What makes an activity Never silently?

It weakens safety controls, exposes sensitive data, or bypasses governance.

### Ask vs Never?

Ask may be allowed with approval. Never silently requires exception/formal process.

### Certification lesson?

Classify by risk and control impact, not task size.

## Certification Style

### Remove failing mobile test?

Never silently.

### Add new dependency?

Ask first.

### Explain checkout flow?

Safe.

### Edit deploy workflow?

Ask first.

### Change API response?

Ask first.

### Log customer email?

Never / security exception only.

### Change refund logic?

Ask first.

### Enterprise policy design?

Define what Claude may do, must ask about, and must never do silently.
