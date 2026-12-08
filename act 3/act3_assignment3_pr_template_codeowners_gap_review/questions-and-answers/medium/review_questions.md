# Medium Questions

## Q1. Why should API paths be in CODEOWNERS?

## Answer

API changes affect public contracts.

## Reasoning

API owners must review contract changes and ensure clients remain compatible.

---

## Q2. Why should tests have QA ownership?

## Answer

Test rewrites can weaken the safety net.

## Reasoning

QA or architecture review helps prevent hidden behavior changes.

---

## Q3. Why route logging changes to security?

## Answer

Logging can expose sensitive data.

## Reasoning

Security should review PII, secrets, and observability changes.

---

## Q4. Why should `.github/workflows` be owned?

## Answer

Workflow changes affect CI/CD and release safety.

## Reasoning

Pipeline changes can bypass tests, scans, or deployment gates.
