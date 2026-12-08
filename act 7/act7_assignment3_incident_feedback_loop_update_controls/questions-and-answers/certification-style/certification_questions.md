# Certification-Style Questions

## Question 1

Claude added customerEmail to production logs and the incident postmortem only says “be more careful.” What is missing?

A. A longer apology  
B. Control updates that prevent recurrence  
C. More code comments  
D. A new branch name  

## Correct Answer

B. Control updates that prevent recurrence

## Reasoning

Mature governance encodes lessons into CLAUDE.md, PR templates, CODEOWNERS, CI, tests, and training.

---

## Question 2

Which control should route logging changes to security/SRE?

A. CODEOWNERS  
B. README  
C. Local IDE settings  
D. Commit message  

## Correct Answer

A. CODEOWNERS

## Reasoning

CODEOWNERS automatically requests responsible reviewers for sensitive paths.

---

## Question 3

Which artifact should clearly prohibit `customerEmail` in production logs?

A. CLAUDE.md  
B. Branch name  
C. Developer memory  
D. Screenshot  

## Correct Answer

A. CLAUDE.md

## Reasoning

Claude and developers need repo-readable rules at the point of work.

---

## Question 4

Which control can automatically detect forbidden PII fields in logging code?

A. CI workflow scan  
B. Meeting notes  
C. README title  
D. Commit author name  

## Correct Answer

A. CI workflow scan

## Reasoning

CI can check code for forbidden fields before merge.

---

## Question 5

The PR template did not ask whether logging changed. What should be added?

A. Logging/security risk section  
B. Favorite programming language  
C. Branch naming rule only  
D. Larger summary field only  

## Correct Answer

A. Logging/security risk section

## Reasoning

Reviewers need explicit disclosure of logging and privacy impact.

---

## Question 6

What test should be added after the incident?

A. Test that forbidden fields such as customerEmail are not logged  
B. Test that comments are longer  
C. Test branch name format  
D. Test README length  

## Correct Answer

A. Test that forbidden fields such as customerEmail are not logged

## Reasoning

A regression test can prevent recurrence.

---

## Question 7

Which statement best captures the incident-feedback lesson?

A. Fix only the code  
B. A mature Claude Code operating model turns incidents into stronger controls  
C. Blame the reviewer only  
D. Disable all tests  

## Correct Answer

B. A mature Claude Code operating model turns incidents into stronger controls

## Reasoning

Governance improves when incident lessons update the control plane.
