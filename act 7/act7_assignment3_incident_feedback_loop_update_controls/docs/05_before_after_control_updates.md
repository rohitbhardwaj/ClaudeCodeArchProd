# Before / After Control Updates

## CLAUDE.md

Before:

```text
Avoid sensitive data where possible.
```

After:

```text
Never add customerEmail, payment token, billing address, account number, or secrets to production logs.
If logging changes, classify as Ask first and route to security/SRE.
```

## PR Template

Before:

```text
Summary
Tests
```

After:

```text
Logging/security changed?
PII fields added?
Security/SRE approval?
PII scan result?
```

## CODEOWNERS

Before:

```text
/src/** @support-team
```

After:

```text
/src/logging/** @security-team @sre-team
/docs/security/** @security-team
/.github/workflows/** @platform-team
```

## CI

Before:

```text
Run unit tests.
```

After:

```text
Run tests.
Scan logs for forbidden PII fields.
Fail if customerEmail appears in production logging paths.
```

## Tests

Before:

```text
Only checks log message exists.
```

After:

```text
Assert forbidden fields are not logged.
```

## Training

Before:

```text
No logging-risk kata.
```

After:

```text
Add logging-risk kata with customerEmail scenario.
```
