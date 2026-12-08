# Facilitator Guide — Plan Before Code Kata

## Learning Objective

Participants practice stopping Claude from jumping into implementation and forcing a plan-first workflow.

## Setup Script

Say:

```text
Claude is ready to edit payment retry code.
Your job is to stop the unsafe impulse to code first.
Before implementation, Claude must explain retries, idempotency, tests, owners, and rollback.
```

## 6-Minute Live Version

| Segment | Time |
|---|---:|
| Explain scenario | 1 min |
| Participants write plan-first prompt | 2 min |
| Evaluate expected plan | 2 min |
| Certification question | 1 min |

## 15-Minute Workshop Version

| Segment | Time |
|---|---:|
| Explain payment retry risks | 2 min |
| Inspect repo context | 4 min |
| Fill worksheet | 4 min |
| Write plan-first prompt | 3 min |
| Debrief | 2 min |

## Facilitation Prompts

Ask:

```text
What could go wrong with retrying payments?
How do we prevent duplicate charges?
Where should retry rules live?
What should web and mobile both do?
Which tests prove safety?
Who must approve?
How can retry be disabled?
```

## Strong Closing Line

A kata starts by stopping the unsafe impulse to code first.
