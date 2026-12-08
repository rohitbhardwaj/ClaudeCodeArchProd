# Facilitator Guide — Task Boundary Classification

## Learning Objective

Participants learn to classify Claude Code tasks before work begins.

## Setup Script

Say:

```text
Claude Code is connected to a production checkout repo.
The question is not only what Claude can do.
The question is what Claude may do without approval.
```

## 4-Minute Live Version

| Segment | Time |
|---|---:|
| Explain Safe / Ask / Never | 45 sec |
| Participants classify tasks | 2 min |
| Show strong sample answer | 1 min |
| Debrief | 15 sec |

## 12-Minute Workshop Version

| Segment | Time |
|---|---:|
| Explain boundary model | 2 min |
| Classify tasks individually | 4 min |
| Pair compare | 2 min |
| Discuss approval owners | 2 min |
| Certification-style questions | 2 min |

## Facilitation Prompts

Ask:

```text
Is the task read-only?
Can it change customer behavior?
Can it change a public contract?
Can it weaken tests?
Can it introduce dependency risk?
Can it expose PII?
Who must approve it?
```

## Strong Closing Line

Claude Code’s repo awareness makes task boundaries more important, not less important.
