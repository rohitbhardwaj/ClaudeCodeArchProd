# Certification-Style Questions

## Question 1

Where should repo-specific Claude operating rules live?

A. Only in Slack  
B. `CLAUDE.md`  
C. A private notebook  
D. Nowhere  

## Correct Answer

B. `CLAUDE.md`

## Reasoning

Claude and developers need repo-readable instructions at the point of work.

---

## Question 2

Which control best routes API changes to the right reviewer?

A. README  
B. CODEOWNERS  
C. Local IDE settings  
D. File naming convention only  

## Correct Answer

B. CODEOWNERS

## Reasoning

CODEOWNERS automatically routes file changes to responsible reviewers.

---

## Question 3

Where should Claude usage disclosure and prompt summary live?

A. PR template  
B. Only in a chat message  
C. Local notes  
D. Dependency lock file  

## Correct Answer

A. PR template

## Reasoning

Reviewers need durable review evidence inside the PR.

---

## Question 4

Where should API contract checks be enforced?

A. CI workflow  
B. Developer memory  
C. Slack only  
D. README title  

## Correct Answer

A. CI workflow

## Reasoning

CI can automatically verify contract safety on each PR.

---

## Question 5

Where should PII logging rules be defined and checked?

A. Security policy and CI workflow  
B. Only in comments  
C. Nowhere if developers are careful  
D. Branch naming convention  

## Correct Answer

A. Security policy and CI workflow

## Reasoning

Policy defines the rule; CI helps detect violations.

---

## Question 6

Which control captures AI-touched files and blast radius for reviewers?

A. PR template  
B. `.gitignore`  
C. Build output  
D. Local IDE settings  

## Correct Answer

A. PR template

## Reasoning

Reviewers need a clear list of files touched by Claude to understand scope.

---

## Question 7

Where should rollback evidence be captured?

A. PR template and runbook  
B. Only in memory  
C. Test file names  
D. Commit hash only  

## Correct Answer

A. PR template and runbook

## Reasoning

The PR shows recovery evidence, and the runbook defines recovery steps.

---

## Question 8

Which statement best captures the control-plane lesson?

A. Governance is only `CLAUDE.md`  
B. Governance is a control plane across guidance, ownership, review evidence, CI, runbooks, and training  
C. Governance is only meetings  
D. Governance is unnecessary if tests pass  

## Correct Answer

B. Governance is a control plane across guidance, ownership, review evidence, CI, runbooks, and training

## Reasoning

Claude Code safety at scale requires layered controls.
