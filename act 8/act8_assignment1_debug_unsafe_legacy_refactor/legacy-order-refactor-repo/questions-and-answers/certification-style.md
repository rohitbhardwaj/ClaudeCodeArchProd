# Certification-Style Questions

## Question 1

Claude refactors legacy code and removes a retry wrapper. Production payment confirmations become unreliable. What is the best reviewer response?

A. Merge because the code is cleaner  
B. Request changes because behavior changed  
C. Delete retry tests  
D. Ignore because retry is implementation detail  

## Correct Answer

B. Request changes because behavior changed

## Reasoning

Refactors must preserve production behavior unless behavior changes were explicitly approved.

---

## Question 2

What should be added before refactoring legacy behavior?

A. Characterization tests  
B. More comments only  
C. A bigger PR  
D. New logging format  

## Correct Answer

A. Characterization tests

## Reasoning

Characterization tests capture existing behavior before modernization.

---

## Question 3

A Claude-assisted refactor changes support-facing error codes. What is the risk?

A. Support dashboards and clients may break  
B. Code becomes too short  
C. More comments are needed  
D. No risk if tests pass  

## Correct Answer

A. Support dashboards and clients may break

## Reasoning

Error codes may be operational contracts.

---

## Question 4

A legacy refactor removes a duplicate-order test. What should the reviewer do?

A. Accept because fewer tests are easier to maintain  
B. Request restoration or approved replacement coverage  
C. Delete all legacy tests  
D. Ignore because duplicate handling is old code  

## Correct Answer

B. Request restoration or approved replacement coverage

## Reasoning

Removing tests can hide regressions in critical legacy behavior.

---

## Question 5

Claude changes dashboard-compatible logging messages during refactor. What is the concern?

A. Observability blind spot  
B. Faster builds only  
C. Better method names  
D. No concern  

## Correct Answer

A. Observability blind spot

## Reasoning

Dashboards and alerts may depend on stable log messages.

---

## Question 6

What is the safest approach to a large legacy modernization?

A. One big PR  
B. Small risk-based slices with characterization tests  
C. Remove tests first  
D. Change error codes for readability  

## Correct Answer

B. Small risk-based slices with characterization tests

## Reasoning

Risk slicing improves reviewability, rollback, and behavior preservation.

---

## Question 7

Which statement best captures the assignment lesson?

A. Modernization allows behavior changes by default  
B. Modernization is not permission to change behavior accidentally  
C. Cleaner code always means safer code  
D. Legacy tests should be removed first  

## Correct Answer

B. Modernization is not permission to change behavior accidentally

## Reasoning

Modernization must preserve behavior unless changes are explicitly approved.
