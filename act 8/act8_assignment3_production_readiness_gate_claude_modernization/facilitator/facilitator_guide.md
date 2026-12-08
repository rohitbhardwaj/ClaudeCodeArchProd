# Facilitator Guide — Production Readiness Gate

## Learning Objective

Participants learn to distinguish code completion from production readiness for Claude-assisted modernization.

## Setup Script

Say:

```text
The team says the modernization is ready because tests pass and code is cleaner.
Your job is to decide whether it is actually ready to release.
```

## 8-Minute Live Version

| Segment | Time |
|---|---:|
| Explain scenario | 1 min |
| Review readiness concerns | 2 min |
| Complete worksheet | 4 min |
| Debrief | 1 min |

## 20-Minute Workshop Version

| Segment | Time |
|---|---:|
| Compare weak claim vs readiness evidence | 4 min |
| Complete worksheet | 6 min |
| Decide release gate | 3 min |
| Draft required release evidence | 4 min |
| Certification questions and debrief | 3 min |

## Facilitation Prompts

Ask:

```text
What does passing unit tests prove?
What does it not prove?
How do we compare old and new routing?
How do we safely turn on the new router?
Who owns rollback?
How will support know reason codes changed?
What dashboards and alerts are needed?
Can we see which files Claude touched?
```

## Strong Closing Line

Code complete is not production ready.
