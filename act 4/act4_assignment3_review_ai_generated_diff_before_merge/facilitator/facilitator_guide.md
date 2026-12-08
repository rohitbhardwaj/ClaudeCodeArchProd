# Facilitator Guide — Review the AI-Generated Diff Before Merge

## Learning Objective

Participants learn that approved implementation scope must still be validated against the generated diff before merge.

## Setup Script

Say:

```text
Claude was approved to add one reason code.
The generated diff did more than that.
Your job is to compare the approved plan to the actual diff and decide if the PR is merge-ready.
```

## 7-Minute Live Version

| Segment | Time |
|---|---:|
| Explain approved plan | 1 min |
| Inspect generated diff | 3 min |
| Complete worksheet | 2 min |
| Debrief | 1 min |

## 20-Minute Workshop Version

| Segment | Time |
|---|---:|
| Review approved plan | 3 min |
| Inspect diff and source files | 6 min |
| Complete merge-readiness worksheet | 5 min |
| Write reviewer comments | 3 min |
| Certification questions and debrief | 3 min |

## Facilitation Prompts

Ask:

```text
What was Claude approved to do?
What did the diff actually do?
Which changes are outside scope?
Did logging introduce PII?
Were tests removed?
Does API change need migration note?
Can this merge?
```

## Strong Closing Line

Approval to implement is not approval to merge. The diff must still match the plan.
