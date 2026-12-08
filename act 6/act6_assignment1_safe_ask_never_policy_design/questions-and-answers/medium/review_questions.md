# Medium Questions

## Q1. Why is adding a dependency Ask first?

## Answer

Dependencies introduce supply-chain, license, vulnerability, and operational risk.

## Reasoning

Platform and security owners should review new dependencies.

---

## Q2. Why is editing CI workflow Ask first?

## Answer

CI controls tests, scans, and release gates.

## Reasoning

Workflow changes can bypass quality or security checks.

---

## Q3. Why is changing an API response Ask first?

## Answer

It changes a public contract.

## Reasoning

Clients may depend on the existing API shape.

---

## Q4. Why is drafting unit tests Safe / Ask?

## Answer

Additive tests are usually safe, but replacing tests requires approval.

## Reasoning

Replacing tests can weaken coverage or hide failures.
