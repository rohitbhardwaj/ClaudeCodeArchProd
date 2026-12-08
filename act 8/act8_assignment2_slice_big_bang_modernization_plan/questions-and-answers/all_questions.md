# All Questions and Answers

## Easy

### Why is big-bang PR risky?

It changes too many areas at once.

### What should be first?

Characterization tests.

### What should be last?

Removing legacy code.

### Why add observability early?

To measure current behavior before changing it.

## Medium

### Why separate API changes?

Public contracts need owner review and migration planning.

### Why separate dependencies?

They introduce supply-chain and vulnerability risk.

### Why separate CI workflow changes?

CI controls quality and release gates.

### Why parity tests?

They compare old and new behavior.

## Advanced

### Slice by risk?

Group changes by validation boundary, owner, and rollback impact.

### Bad slice?

Combines unrelated risks like API, dependency, behavior, and CI.

### How use Claude Code?

Ask for risk analysis, slices, owners, validation before editing.

### Certification lesson?

Evaluate modernization by slice safety, validation, owner routing, rollback.

## Certification Style

### One huge PR?

Split into smaller risk-based slices.

### First slice?

Add characterization tests.

### Remove legacy when?

Only after parity is proven.

### Separate API?

Public contract review and migration.

### Separate dependencies?

Supply-chain/vulnerability risk.

### Test for old/new match?

Parity test.

### Assignment lesson?

Safe modernization is sliced by risk, not convenience.
