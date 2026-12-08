# Certification-Style Questions

## Question 1

An enterprise has no Safe / Ask / Never policy and inconsistent CODEOWNERS. What is the best rollout recommendation?

A. Ready to scale  
B. Pilot with restrictions or not ready, depending on risk  
C. Full rollout because the pilot succeeded  
D. Allow production changes immediately  

## Correct Answer

B. Pilot with restrictions or not ready, depending on risk

## Reasoning

A successful pilot does not mean enterprise controls are ready.

---

## Question 2

Which evidence most strongly supports readiness to scale Claude Code?

A. Developers like using it  
B. Every repo has a consistent governance baseline and review controls  
C. Claude generated many lines of code  
D. One team had a successful demo  

## Correct Answer

B. Every repo has a consistent governance baseline and review controls

## Reasoning

Enterprise readiness depends on repeatable controls, not isolated success.

---

## Question 3

Only 6 of 20 repos have `CLAUDE.md`. What is the main gap?

A. Most repos lack agent-readable guidance  
B. Too many tests exist  
C. Developers are overtrained  
D. The pilot cannot produce value  

## Correct Answer

A. Most repos lack agent-readable guidance

## Reasoning

Claude and developers need repo-specific guidance at the point of work.

---

## Question 4

Only 5 repos have AI disclosure in PR templates. What is the risk?

A. Reviewers lack transparency and prompt context  
B. Code will not compile  
C. Branches cannot be created  
D. Documentation is too long  

## Correct Answer

A. Reviewers lack transparency and prompt context

## Reasoning

Reviewers need to know whether Claude was used, what it was asked, and what files it touched.

---

## Question 5

Security wants dependency controls before rollout. What should be added?

A. Dependency policy and CI dependency scans  
B. More Slack messages  
C. Larger pull requests  
D. Fewer tests  

## Correct Answer

A. Dependency policy and CI dependency scans

## Reasoning

Dependencies introduce supply-chain, license, and vulnerability risk.

---

## Question 6

SRE wants rollback evidence for production-impacting changes. Where should this be required?

A. PR template and rollback runbook  
B. Only in a hallway discussion  
C. File names only  
D. Nowhere if tests pass  

## Correct Answer

A. PR template and rollback runbook

## Reasoning

The PR captures recovery evidence, and the runbook defines recovery steps.

---

## Question 7

Which activity should be allowed during a restricted pilot?

A. Autonomous production payment changes  
B. Read-only analysis and documentation updates  
C. Removing failing tests  
D. Logging customer emails  

## Correct Answer

B. Read-only analysis and documentation updates

## Reasoning

These provide value while keeping risk low.

---

## Question 8

Which statement best captures the rollout lesson?

A. Scale Claude Code first and controls later  
B. Enterprise rollout should scale controls before it scales Claude Code usage  
C. A demo proves readiness  
D. Metrics are unnecessary  

## Correct Answer

B. Enterprise rollout should scale controls before it scales Claude Code usage

## Reasoning

Enterprise readiness requires governance baseline, review controls, security gates, and learning loops.
