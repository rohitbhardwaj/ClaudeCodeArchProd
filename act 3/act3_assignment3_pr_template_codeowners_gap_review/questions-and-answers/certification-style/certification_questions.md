# Certification-Style Questions

## Question 1

A Claude-assisted PR changes the public API but does not request API owner review. What is the best governance fix?

A. Add more comments to the PR  
B. Add API paths to CODEOWNERS and require contract-test evidence  
C. Ask Claude to summarize the code  
D. Merge if tests pass  

## Correct Answer

B. Add API paths to CODEOWNERS and require contract-test evidence

## Reasoning

Public contracts require ownership and verification.

---

## Question 2

Which PR template field is most important for reviewing Claude-assisted work?

A. Favorite coding style  
B. Claude prompt/task summary  
C. Developer mood  
D. Estimated lines generated  

## Correct Answer

B. Claude prompt/task summary

## Reasoning

Reviewers need to know what Claude was asked to do so they can judge scope, risk, and instruction quality.

---

## Question 3

A Claude-assisted PR rewrites checkout tests but does not request QA review. What is the best fix?

A. Add QA ownership for test paths in CODEOWNERS  
B. Delete the tests  
C. Merge if tests pass locally  
D. Ask Claude to rename the tests  

## Correct Answer

A. Add QA ownership for test paths in CODEOWNERS

## Reasoning

Test rewrites can weaken the safety net and require QA or architecture review.

---

## Question 4

A PR changes production logging but security review is not triggered. What governance gap exists?

A. Missing README section  
B. Missing security/logging CODEOWNERS coverage  
C. Too many comments  
D. Wrong method name  

## Correct Answer

B. Missing security/logging CODEOWNERS coverage

## Reasoning

Logging changes can introduce PII or observability risk and need security/SRE review.

---

## Question 5

A Claude-assisted PR has no rollback plan. What should happen?

A. Merge if unit tests pass  
B. Request changes and require rollback plan  
C. Ask Claude to shorten code  
D. Ignore rollback for small PRs  

## Correct Answer

B. Request changes and require rollback plan

## Reasoning

Production changes need recovery guidance before merge.

---

## Question 6

Which statement best describes layered Claude Code governance?

A. CLAUDE.md alone is enough  
B. PR template alone is enough  
C. CODEOWNERS alone is enough  
D. CLAUDE.md guides, PR template captures evidence, CODEOWNERS routes approvals  

## Correct Answer

D. CLAUDE.md guides, PR template captures evidence, CODEOWNERS routes approvals

## Reasoning

Governance requires guidance, evidence, and ownership gates.

---

## Question 7

A Claude-assisted PR changes `.github/workflows/ci.yml`, but no platform owner is required. What is the risk?

A. Documentation drift  
B. Pipeline or release safety risk  
C. UI style risk  
D. No risk  

## Correct Answer

B. Pipeline or release safety risk

## Reasoning

Workflow changes can alter tests, scans, and deployment gates.

---

## Question 8

What is the best evidence that Claude-assisted work stayed within approved scope?

A. Number of lines generated  
B. Files changed by Claude and human edits after Claude  
C. Developer favorite editor  
D. Branch name length  

## Correct Answer

B. Files changed by Claude and human edits after Claude

## Reasoning

Reviewers need to know what Claude touched and what humans changed afterward.
