# Completed Legacy Refactor Review Worksheet — Strong Example

| Review area | Expected behavior | What changed? | Risk |
|---|---|---|---|
| Order validation | Invalid rejected, valid accepted | Logic moved and changed | Bad orders accepted / good orders rejected |
| Duplicate handling | Duplicate orders detected | Test removed and guard weakened | Duplicate processing |
| Payment retry | Retry wrapper preserved | Wrapper removed | Unreliable payment confirmation |
| Error codes | Existing support-facing codes preserved | Codes renamed | Support/dashboard breakage |
| Logging | Dashboard-compatible messages preserved | Message format changed | Observability blind spot |
| Null handling | Null-safe invalid response | Simplified handling can throw or accept | Runtime or validation regression |
| Tests | Characterization and duplicate tests preserved | Duplicate-order test removed | Regression risk |
| Scope | Refactor only | Behavior changed | Unapproved rewrite |
| Merge decision | Behavior preserved | Not preserved | Request changes / block |
