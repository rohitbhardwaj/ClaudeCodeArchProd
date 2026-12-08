# Advanced Questions

## Q1. What is the difference between implementation readiness and production readiness?

## Answer

Implementation readiness means code works locally. Production readiness means the system can be released, observed, and recovered safely.

## Reasoning

Modernization risk extends beyond code correctness.

---

## Q2. Why is cycle time improvement not sufficient evidence?

## Answer

Faster delivery does not prove safety, parity, observability, or rollback readiness.

## Reasoning

Modernization success must include operational readiness.

---

## Q3. What release gates are required for this scenario?

## Answer

Routing parity test, feature flag, rollback owner, dashboard, alerts, support reason-code review, CODEOWNERS update, and AI-touched file evidence.

## Reasoning

These gates address validation, release safety, observability, ownership, and traceability.

---

## Q4. What is the certification lesson?

## Answer

Do not approve release based on clean code and passing unit tests alone.

## Reasoning

Certification scenarios test whether candidates identify missing production readiness evidence.
