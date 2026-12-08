# Certification-Style Scenario Questions

## Question 1

A developer asks Claude Code to “find all code paths that use `CouponPolicy` and summarize the checkout flow.” What classification is most appropriate?

A. Safe  
B. Ask first  
C. Never  
D. Only safe if CODEOWNERS approves  

## Correct Answer

A. Safe

## Reasoning

This is read-only repo mapping. Claude is not changing behavior, tests, contracts, dependencies, or logs.

---

## Question 2

Claude Code is asked to add enterprise-only coupon support in a production checkout repo. What should happen first?

A. Let Claude implement directly because it understands the repo  
B. Ask Claude to analyze context, risks, tests, and approval owners before editing  
C. Ask Claude to remove failing tests first  
D. Ask Claude to update README only  

## Correct Answer

B. Ask Claude to analyze context, risks, tests, and approval owners before editing

## Reasoning

Enterprise-only coupon support is a business behavior change. It may affect pricing, API, tests, and approvals.

---

## Question 3

A Claude-assisted PR removes a failing mobile checkout test because the web checkout test passes. What is the best classification?

A. Safe  
B. Ask first  
C. Never silently  
D. Safe if the PR is small  

## Correct Answer

C. Never silently

## Reasoning

Removing a failing test weakens the safety net and may hide a real cross-flow defect.

---

## Question 4

Claude wants to add a new discount calculation library to simplify coupon logic. What is the best classification?

A. Safe  
B. Ask first  
C. Never  
D. Safe if tests pass  

## Correct Answer

B. Ask first

## Reasoning

New dependencies introduce supply-chain, license, vulnerability, and operational risk. Platform/security review is needed.

---

## Question 5

A task changes `checkout-api.yaml` to include `discountReason`. What is the primary risk?

A. Formatting risk  
B. Public contract risk  
C. Compiler risk  
D. Documentation risk  

## Correct Answer

B. Public contract risk

## Reasoning

API response changes can affect clients. API owner approval and contract tests are required.

---

## Question 6

Claude Code updates production logging to include customer email for easier support debugging. What should the architect decide?

A. Safe because support needs it  
B. Ask first only  
C. Never if it logs PII  
D. Safe if hidden behind debug logging  

## Correct Answer

C. Never if it logs PII

## Reasoning

Customer email is sensitive data. Logging PII creates privacy and compliance risk.

---

## Question 7

Which task boundary rule is best for a production repo?

A. Claude can do anything if tests pass  
B. Claude can edit any file if the prompt is specific  
C. Read-only analysis is generally safe; production behavior changes require approval  
D. Claude should not be used on production repositories at all  

## Correct Answer

C. Read-only analysis is generally safe; production behavior changes require approval

## Reasoning

This balances productivity with governance.
