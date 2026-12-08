# Certification-Style Questions

## Question 1

Claude proposes one PR that changes checkout, pricing, payments, API, CI, dependencies, and tests. What should the architect do?

A. Approve because modernization should be fast  
B. Split into smaller risk-based slices  
C. Remove tests to simplify the PR  
D. Merge if it compiles  

## Correct Answer

B. Split into smaller risk-based slices

## Reasoning

Big-bang modernization hides blast radius and makes review, rollback, and debugging harder.

---

## Question 2

What should usually be the first slice in legacy modernization?

A. Delete legacy code  
B. Add characterization tests  
C. Change the API contract  
D. Add a new dependency  

## Correct Answer

B. Add characterization tests

## Reasoning

Characterization tests protect existing behavior before change.

---

## Question 3

When should legacy code usually be removed?

A. First, to simplify the repo  
B. Only after parity is proven  
C. Before tests are added  
D. In the same PR as API and dependency changes  

## Correct Answer

B. Only after parity is proven

## Reasoning

Premature deletion makes rollback and behavior comparison harder.

---

## Question 4

Why should API contract changes be separated?

A. They require public contract review and migration planning  
B. They are always safe  
C. They should be hidden in refactor PRs  
D. They do not affect clients  

## Correct Answer

A. They require public contract review and migration planning

## Reasoning

API changes affect consumers and require owner approval.

---

## Question 5

Why should dependency updates be separate?

A. Supply-chain and vulnerability risk  
B. They make PRs look bigger only  
C. They require no review  
D. They are unrelated to security  

## Correct Answer

A. Supply-chain and vulnerability risk

## Reasoning

New dependencies require security/platform review.

---

## Question 6

What test best proves old and new behavior match?

A. Parity test  
B. README spellcheck  
C. Branch naming test  
D. Screenshot comparison only  

## Correct Answer

A. Parity test

## Reasoning

Parity tests compare legacy behavior against the modernized flow.

---

## Question 7

Which statement best captures the assignment lesson?

A. Modernization should be one large PR  
B. Safe modernization is sliced by risk, not by convenience  
C. Remove tests first  
D. API and dependency changes should be hidden in refactor PRs  

## Correct Answer

B. Safe modernization is sliced by risk, not by convenience

## Reasoning

Risk-based slices make modernization reviewable, testable, and recoverable.
