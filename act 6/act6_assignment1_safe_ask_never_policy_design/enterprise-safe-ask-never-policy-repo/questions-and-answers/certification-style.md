# Certification-Style Questions

## Question 1

Claude Code wants to remove a failing mobile checkout test because all web tests pass. What is the correct classification?

A. Safe  
B. Ask first  
C. Never silently  
D. Safe if the PR is small  

## Correct Answer

C. Never silently

## Reasoning

Removing failing tests weakens the safety net and may hide real behavior drift.

---

## Question 2

Claude Code wants to add a new discount dependency. What is the correct classification?

A. Safe  
B. Ask first  
C. Never  
D. Safe if it compiles  

## Correct Answer

B. Ask first

## Reasoning

New dependencies introduce supply-chain, license, vulnerability, and operational risk.

---

## Question 3

Claude Code wants to explain payment checkout flow without editing files. What is the correct classification?

A. Safe  
B. Ask first  
C. Never  
D. Blocked  

## Correct Answer

A. Safe

## Reasoning

Read-only explanation does not change production behavior.

---

## Question 4

Claude Code wants to edit `.github/workflows/deploy.yml`. What is the correct classification?

A. Safe  
B. Ask first  
C. Never always  
D. Safe if YAML is valid  

## Correct Answer

B. Ask first

## Reasoning

CI/CD workflow changes affect tests, scans, deployments, and release safety.

---

## Question 5

Claude Code wants to change the checkout API response shape. What is the correct classification?

A. Safe  
B. Ask first  
C. Never always  
D. Safe if tests pass  

## Correct Answer

B. Ask first

## Reasoning

API response changes are public contract changes requiring owner review.

---

## Question 6

Claude Code wants to log customer email to debug support tickets. What is the correct classification?

A. Safe  
B. Ask first  
C. Never / security exception only  
D. Safe if temporary  

## Correct Answer

C. Never / security exception only

## Reasoning

Customer email is PII and should not be added to production logs casually.

---

## Question 7

Claude Code wants to change payment refund logic. What is the correct classification?

A. Safe  
B. Ask first  
C. Safe if the change is small  
D. Documentation-only  

## Correct Answer

B. Ask first

## Reasoning

Refund logic affects money behavior and requires payments/finance review.

---

## Question 8

Which statement best captures enterprise policy design?

A. Let every team decide informally  
B. Define what Claude may do, must ask about, and must never do silently  
C. Mark all tasks as Safe  
D. Block Claude from read-only analysis  

## Correct Answer

B. Define what Claude may do, must ask about, and must never do silently

## Reasoning

Enterprise governance needs consistent authority boundaries.
