# Root Cause Analysis

## Direct Cause

Claude added `customerEmail` to production logs.

## Contributing Causes

```text
CLAUDE.md did not explicitly prohibit customerEmail.
PR template did not ask whether logging changed.
CODEOWNERS did not route logging to security/SRE.
CI did not scan for PII fields.
Tests did not check forbidden fields.
Reviewer checklist did not include privacy review.
Training lacked logging-risk kata.
```

## Root Governance Cause

The incident lesson had not been encoded into the control plane.
