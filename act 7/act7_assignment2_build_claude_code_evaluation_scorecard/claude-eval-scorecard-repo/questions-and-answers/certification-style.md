# Certification-Style Questions

## Question 1

A team reports faster PRs, but review rework and incidents increased. What does this indicate?

A. Claude Code is fully successful  
B. Speed improved but governance quality may be declining  
C. Tests are unnecessary  
D. Rollout should expand immediately  

## Correct Answer

B. Speed improved but governance quality may be declining

## Reasoning

Speed alone is not success if quality, safety, or review burden worsens.

---

## Question 2

Which metric best detects scope drift?

A. Number of comments in code  
B. Diff compared against approved plan  
C. Developer satisfaction only  
D. Branch name length  

## Correct Answer

B. Diff compared against approved plan

## Reasoning

Scope drift is detected by comparing what was approved to what actually changed.

---

## Question 3

Which signal suggests Claude-assisted tests are weak?

A. Failure and edge tests added  
B. Only happy-path tests added  
C. Tests linked in PR  
D. Regression tests preserved  

## Correct Answer

B. Only happy-path tests added

## Reasoning

Happy-path-only tests do not prove failure behavior or edge cases.

---

## Question 4

A dependency was added without security review. Which evaluation area catches this?

A. Dependency safety  
B. Branch naming  
C. Code formatting  
D. Meeting attendance  

## Correct Answer

A. Dependency safety

## Reasoning

Dependency safety tracks approval and scan status for new dependencies.

---

## Question 5

Rollback evidence is inconsistent. Which area should the scorecard include?

A. Rollback readiness  
B. Developer mood  
C. Comment length  
D. IDE preference  

## Correct Answer

A. Rollback readiness

## Reasoning

Production-impacting changes must have a clear disable or revert path.

---

## Question 6

Which metric best evaluates maintainability?

A. Architecture fit / right-layer changes  
B. Number of generated lines  
C. PR title length  
D. Developer enthusiasm  

## Correct Answer

A. Architecture fit / right-layer changes

## Reasoning

Maintainability depends on whether changes fit the system architecture.

---

## Question 7

Which statement best captures the scorecard lesson?

A. More generated code means success  
B. Claude Code success must be measured by governed outcomes, not just speed  
C. Tests are optional if developers feel faster  
D. Incidents do not matter if cycle time improves  

## Correct Answer

B. Claude Code success must be measured by governed outcomes, not just speed

## Reasoning

Enterprise success requires speed, quality, safety, maintainability, and learning.
