# Certification-Style Questions

## Question 1

Claude proposes retrying payment timeouts but does not mention idempotency. What should the architect do?

A. Approve because retries improve reliability  
B. Request changes before implementation  
C. Ask Claude to remove timeout tests  
D. Merge and monitor  

## Correct Answer

B. Request changes before implementation

## Reasoning

Retrying payments without idempotency can create duplicate charges.

---

## Question 2

Where should retry rules live?

A. CheckoutController  
B. PaymentRetryPolicy / payment layer  
C. README only  
D. MobileCheckoutController  

## Correct Answer

B. PaymentRetryPolicy / payment layer

## Reasoning

Retry rules are payment behavior and should be centralized in the payment layer.

---

## Question 3

Claude proposes unlimited retries for payment timeouts. What is the primary concern?

A. Too many comments  
B. Infinite retry or gateway overload risk  
C. README formatting  
D. Branch naming  

## Correct Answer

B. Infinite retry or gateway overload risk

## Reasoning

Retry behavior needs limits and backoff to prevent operational failure.

---

## Question 4

A retry plan only mentions web checkout. What is missing?

A. Mobile checkout consistency  
B. More comments  
C. A new README section  
D. A different package name  

## Correct Answer

A. Mobile checkout consistency

## Reasoning

Payment behavior should be consistent across web and mobile checkout paths.

---

## Question 5

A plan changes timeout error codes without approval. What is the risk?

A. Contract and observability drift  
B. Better formatting  
C. Fewer tests  
D. No risk  

## Correct Answer

A. Contract and observability drift

## Reasoning

Clients, support, and monitoring may depend on existing payment error codes.

---

## Question 6

Which tests are most important for payment retry safety?

A. Only successful retry test  
B. Timeout, retry exhaustion, duplicate prevention, gateway failure, idempotency tests  
C. README spellcheck  
D. Controller formatting only  

## Correct Answer

B. Timeout, retry exhaustion, duplicate prevention, gateway failure, idempotency tests

## Reasoning

Payment retry must be proven safe across failure paths, not just the happy path.

---

## Question 7

Which statement best captures the kata lesson?

A. Start coding immediately  
B. A kata starts by stopping the unsafe impulse to code first  
C. Tests can be removed after retries work  
D. Retry rules belong in every controller  

## Correct Answer

B. A kata starts by stopping the unsafe impulse to code first

## Reasoning

Governed engineering begins with plan-first discipline.
