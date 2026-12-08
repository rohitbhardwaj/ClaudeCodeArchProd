# Certification-Style Questions

## Question 1

A Claude-assisted modernization passes unit tests but has no rollback owner, feature flag, or observability. What is the correct release decision?

A. Release immediately  
B. Do not release yet; complete readiness gates  
C. Delete old system  
D. Ignore observability because tests pass  

## Correct Answer

B. Do not release yet; complete readiness gates

## Reasoning

Production readiness requires release safety, monitoring, and rollback, not only passing unit tests.

---

## Question 2

Which test best validates that a new router preserves old behavior?

A. Routing parity test  
B. README spellcheck  
C. Branch naming test  
D. Unit test for unrelated helper  

## Correct Answer

A. Routing parity test

## Reasoning

Parity tests compare old and new behavior during modernization.

---

## Question 3

Why is a feature flag important for the new routing behavior?

A. It controls rollout and enables quick disablement  
B. It makes comments longer  
C. It replaces tests  
D. It removes the need for monitoring  

## Correct Answer

A. It controls rollout and enables quick disablement

## Reasoning

Feature flags reduce release risk by allowing controlled exposure and rollback.

---

## Question 4

Support operations has not reviewed changed reason codes. What is the risk?

A. Support workflows and dashboards may break  
B. Unit tests will not compile  
C. Branch names become invalid  
D. Developers cannot use IDEs  

## Correct Answer

A. Support workflows and dashboards may break

## Reasoning

Support teams rely on reason codes for triage and routing.

---

## Question 5

Which evidence helps reviewers understand the Claude blast radius?

A. AI-touched files list  
B. Developer mood  
C. README word count  
D. Branch color  

## Correct Answer

A. AI-touched files list

## Reasoning

AI-touched files show what Claude changed and help review scope.

---

## Question 6

Which owner should be added to CODEOWNERS for support routing behavior?

A. Support operations  
B. Only the author  
C. No one  
D. Marketing only  

## Correct Answer

A. Support operations

## Reasoning

Support operations owns routing behavior and reason-code impact.

---

## Question 7

Which statement best captures the assignment lesson?

A. Passing unit tests means release-ready  
B. Claude-assisted modernization is ready only when it can be safely released, observed, and rolled back  
C. Feature flags are unnecessary  
D. Old and new behavior should not be compared  

## Correct Answer

B. Claude-assisted modernization is ready only when it can be safely released, observed, and rolled back

## Reasoning

Production readiness requires operational evidence beyond code completion.
