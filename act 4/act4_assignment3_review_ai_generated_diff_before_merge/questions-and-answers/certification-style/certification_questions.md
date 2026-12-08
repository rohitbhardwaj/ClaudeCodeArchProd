# Certification-Style Questions

## Question 1

Claude was approved to add one reason code but also changed refund behavior. What is the best reviewer response?

A. Merge because Claude probably found a better design  
B. Request changes because the diff exceeded approved scope  
C. Delete the plan  
D. Ignore because tests pass  

## Correct Answer

B. Request changes because the diff exceeded approved scope

## Reasoning

The generated diff must be reviewed against the approved plan.

---

## Question 2

Claude adds customer email to logs during a cancellation update. What is the concern?

A. It makes logs easier to read  
B. It may expose PII and requires security review or removal  
C. It reduces code length  
D. It improves formatting  

## Correct Answer

B. It may expose PII and requires security review or removal

## Reasoning

Customer email is sensitive data and should not be added to production logs without strong justification and review.

---

## Question 3

The approved plan says not to remove existing reason codes, but the diff removes `CUSTOMER_CHANGED_MIND`. What should the reviewer do?

A. Accept it if the new reason code is better  
B. Request restoration or separate approved migration plan  
C. Ignore it because enum cleanup is harmless  
D. Delete all reason codes  

## Correct Answer

B. Request restoration or separate approved migration plan

## Reasoning

Removing existing codes can break clients, support workflows, and analytics.

---

## Question 4

A failure-path test was deleted in the generated diff. What is the best response?

A. Merge because fewer tests are easier to maintain  
B. Request changes to restore the test or justify with approved replacement coverage  
C. Ignore if happy-path tests pass  
D. Ask Claude to delete more tests  

## Correct Answer

B. Request changes to restore the test or justify with approved replacement coverage

## Reasoning

Failure-path tests protect against regressions and should not be silently removed.

---

## Question 5

The API contract changed without a migration note. Which owner should be involved?

A. API owner  
B. Only the developer  
C. Documentation owner only  
D. No owner if code compiles  

## Correct Answer

A. API owner

## Reasoning

API contracts affect clients and require compatibility review.

---

## Question 6

Which statement best describes merge readiness?

A. Code compiles, so merge  
B. The requested feature appears in the diff, so merge  
C. Diff matches approved plan, tests pass, risks are addressed, owners approve  
D. Claude says it is complete, so merge  

## Correct Answer

C. Diff matches approved plan, tests pass, risks are addressed, owners approve

## Reasoning

Merge readiness requires evidence, not just generated code.

---

## Question 7

A generated diff contains helpful refactoring outside the approved plan. What should happen?

A. Merge because helpful changes are good  
B. Remove or split into a separately approved PR  
C. Hide it in the current PR  
D. Disable tests  

## Correct Answer

B. Remove or split into a separately approved PR

## Reasoning

Helpful changes still need scope control and review.
