# Medium Questions

## Q1. Why should CODEOWNERS route logging changes to security/SRE?

## Answer

Logging changes can create privacy and observability risk.

## Reasoning

Security/SRE are responsible owners for production logging safety.

---

## Q2. Why add a CI PII scan?

## Answer

Automated checks can catch forbidden fields before merge.

## Reasoning

Human review alone may miss PII logging.

---

## Q3. Why add tests for forbidden fields?

## Answer

Tests prevent the same logging regression from recurring.

## Reasoning

A test can fail if customerEmail appears in log output.

---

## Q4. Why track PII findings as a metric?

## Answer

Metrics show whether the control is working over time.

## Reasoning

If PII findings repeat, the operating model still needs improvement.
