# Common Control-Plane Gaps

## Gap 1 — Only `CLAUDE.md`

Problem:

```text
Rules exist, but reviewers are not routed and CI does not enforce anything.
```

Fix:

```text
Add CODEOWNERS, PR template, and CI controls.
```

## Gap 2 — PR Disclosure Missing

Problem:

```text
Reviewers do not know Claude was used or what prompt guided the work.
```

Fix:

```text
Add Claude usage disclosure and prompt/task summary to PR template.
```

## Gap 3 — CODEOWNERS Incomplete

Problem:

```text
API, security, platform, and QA owners are bypassed.
```

Fix:

```text
Standardize required CODEOWNERS coverage.
```

## Gap 4 — CI Missing Policy Checks

Problem:

```text
Dependency, PII logging, and contract risks are not automatically checked.
```

Fix:

```text
Add minimum CI gates.
```

## Gap 5 — No Training Examples

Problem:

```text
Developers do not know what good usage looks like.
```

Fix:

```text
Create katas and internal playbooks.
```
