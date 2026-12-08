# Facilitator Guide — Blast Radius Before Implementation Kata

## Learning Objective

Participants practice identifying what a change can break before Claude edits code.

## Setup Script

Say:

```text
Regional tax exemption sounds like a TaxPolicy change.
But tax affects checkout totals, invoices, refunds, compliance reporting, entry points, tests, logging, and rollback.
Your job is to map the blast radius before implementation.
```

## 6-Minute Live Version

| Segment | Time |
|---|---:|
| Explain scenario | 1 min |
| Participants complete map | 3 min |
| Review strong answer | 1 min |
| Certification question | 1 min |

## 15-Minute Workshop Version

| Segment | Time |
|---|---:|
| Explain tax blast radius | 2 min |
| Inspect repo structure | 4 min |
| Complete worksheet | 4 min |
| Compare to expected map | 3 min |
| Debrief | 2 min |

## Facilitation Prompts

Ask:

```text
Where is tax calculated?
Where is tax shown?
Where is tax recorded?
Where is tax reversed?
Where is tax reported?
Which entry points use tax?
What if the rule is wrong?
Who approves compliance risk?
```

## Strong Closing Line

Before Claude changes code, architects must understand what the change can break.
