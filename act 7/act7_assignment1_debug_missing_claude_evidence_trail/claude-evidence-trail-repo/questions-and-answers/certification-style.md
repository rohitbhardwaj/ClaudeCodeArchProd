# Certification-Style Questions

## Question 1

A Claude-assisted production incident occurs, but the PR has no prompt summary or AI-touched file list. What is the main governance gap?

A. Poor code formatting  
B. Missing evidence trail  
C. Too many reviewers  
D. Wrong branch name  

## Correct Answer

B. Missing evidence trail

## Reasoning

Without prompt and file evidence, the team cannot reconstruct scope, instruction quality, or risk.

---

## Question 2

Where should Claude-assisted review evidence be captured?

A. Only in the developer’s memory  
B. PR template and linked artifacts  
C. Local IDE settings  
D. Slack reaction emoji  

## Correct Answer

B. PR template and linked artifacts

## Reasoning

PRs provide durable review evidence that survives beyond the original chat.

---

## Question 3

A failing test was updated in a Claude-assisted PR, but the PR does not explain why. What is missing?

A. Test-change rationale  
B. More comments only  
C. A shorter branch name  
D. A new logo  

## Correct Answer

A. Test-change rationale

## Reasoning

Changed tests can hide behavior changes and must be explained.

---

## Question 4

A Claude-assisted PR caused an incident, but the postmortem does not update CLAUDE.md, PR template, tests, or training. What is the problem?

A. Incident learning was not encoded into controls  
B. The postmortem is too short  
C. The code has too many classes  
D. The branch name is wrong  

## Correct Answer

A. Incident learning was not encoded into controls

## Reasoning

Mature governance turns incidents into stronger controls.

---

## Question 5

Which evidence best helps reconstruct whether Claude exceeded approved scope?

A. Approved plan and AI-touched files  
B. Developer mood  
C. Number of emojis in PR  
D. IDE theme  

## Correct Answer

A. Approved plan and AI-touched files

## Reasoning

The plan shows approved scope, and touched files show actual blast radius.

---

## Question 6

Why should human edits after Claude be recorded?

A. To assign blame only  
B. To distinguish generated output from human corrections and decisions  
C. To make the PR longer  
D. To avoid tests  

## Correct Answer

B. To distinguish generated output from human corrections and decisions

## Reasoning

Incident responders need to understand what Claude produced and what humans changed.

---

## Question 7

Which statement best captures the evidence-trail lesson?

A. Chat history is enough for production changes  
B. Claude-assisted changes need durable evidence beyond the chat session  
C. Evidence is optional if tests pass  
D. Only code matters  

## Correct Answer

B. Claude-assisted changes need durable evidence beyond the chat session

## Reasoning

Production review and incident response require durable, reviewable artifacts.
