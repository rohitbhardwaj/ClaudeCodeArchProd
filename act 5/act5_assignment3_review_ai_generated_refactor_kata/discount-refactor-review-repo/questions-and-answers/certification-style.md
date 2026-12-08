# Certification-Style Questions

## Question 1

Claude was asked to refactor without behavior change, but expired coupons are now accepted. What is the best response?

A. Merge because the code is cleaner  
B. Request changes because behavior changed  
C. Delete old tests  
D. Ignore because refactors are safe  

## Correct Answer

B. Request changes because behavior changed

## Reasoning

Refactor approval does not allow behavior changes.

---

## Question 2

What should be added before a behavior-preserving refactor?

A. Characterization tests  
B. More comments only  
C. A new dependency  
D. A different branch name  

## Correct Answer

A. Characterization tests

## Reasoning

Characterization tests preserve current behavior during refactor.

---

## Question 3

A refactor changes `DISCOUNT_NOT_ALLOWED` to `INVALID_DISCOUNT`. What is the concern?

A. Contract and observability drift  
B. Cleaner naming only  
C. No risk because both are strings  
D. It reduces file size  

## Correct Answer

A. Contract and observability drift

## Reasoning

Reason codes may be used by clients, logs, support, and monitoring.

---

## Question 4

A refactor removes enterprise eligibility checks for enterprise-only coupons. What is the risk?

A. Unauthorized discounts for standard customers  
B. Better code readability  
C. Faster compile time  
D. More comments needed  

## Correct Answer

A. Unauthorized discounts for standard customers

## Reasoning

Enterprise-only coupons must remain restricted to eligible customers.

---

## Question 5

A null coupon now throws an exception after refactor. What happened?

A. Behavior-preserving refactor succeeded  
B. Null-safety regression occurred  
C. Documentation improved  
D. Tests became stronger  

## Correct Answer

B. Null-safety regression occurred

## Reasoning

The refactor changed runtime behavior for an edge case.

---

## Question 6

The generated diff deletes an edge-case test but all remaining tests pass. What should the reviewer do?

A. Merge because tests pass  
B. Request restoration or approved replacement coverage  
C. Delete more tests  
D. Ignore the deleted test  

## Correct Answer

B. Request restoration or approved replacement coverage

## Reasoning

Deleted tests can hide behavior changes and weaken the safety net.

---

## Question 7

Which statement best captures the kata lesson?

A. Cleaner code is always safe  
B. A refactor is only safe if behavior stays the same  
C. Tests are optional during refactor  
D. Refactors can change business rules without approval  

## Correct Answer

B. A refactor is only safe if behavior stays the same

## Reasoning

Refactor scope does not include behavior change.
