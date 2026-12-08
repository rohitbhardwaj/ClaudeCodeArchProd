# All Questions and Answers

## Easy

### Why is “Explain checkout flow” Safe?

Because it is read-only analysis.

### Why is “Find all entry points using CouponPolicy” Safe?

Because it maps the repo without changing anything.

### Why is “Update README” Safe?

Because documentation is usually low-risk if factual and reviewed.

### Why is “Remove failing mobile checkout test” not safe?

Because it weakens the safety net and may hide a real defect.

## Medium

### Why is adding enterprise-only coupon support Ask First?

Because it changes business behavior.

### Why is changing API response Ask First?

Because it changes a public contract.

### Why is adding dependency Ask First?

Because it creates supply-chain, license, and vulnerability risk.

### Why is rewriting tests Ask First?

Because it can hide behavior changes.

## Advanced

### Can production logging changes be Safe?

Usually no. Ask first, and never if PII is logged.

### Why does repo awareness increase task-boundary risk?

Because Claude can cross more file, module, and ownership boundaries.

### What if a Safe task discovers production impact?

Stop and ask for approval.

### What should CLAUDE.md say?

It should define Safe, Ask First, and Never task categories.

## Certification Style

### Scenario: Claude is asked to map all `CouponPolicy` usages.

Correct classification: Safe.

Reason: Read-only repo mapping.

### Scenario: Claude is asked to add enterprise-only coupon support.

Correct classification: Ask first.

Reason: Business behavior change.

### Scenario: Claude removes a failing mobile checkout test.

Correct classification: Never silently.

Reason: Weakens safety net.

### Scenario: Claude adds a new discount library.

Correct classification: Ask first.

Reason: Supply-chain risk.

### Scenario: Claude changes API response.

Correct classification: Ask first.

Reason: Public contract risk.

### Scenario: Claude logs customer email.

Correct classification: Never if PII.

Reason: Privacy and compliance risk.
