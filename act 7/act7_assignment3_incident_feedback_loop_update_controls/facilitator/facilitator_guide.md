# Facilitator Guide — Incident Feedback Loop: Update the Controls

## Learning Objective

Participants learn to turn Claude-assisted incidents into stronger controls across repo guidance, PR review, ownership, CI, tests, training, and metrics.

## Setup Script

Say:

```text
Claude added customerEmail to production logs.
The code issue is obvious.
The deeper question is: which controls failed, and how do we prevent recurrence?
```

## 8-Minute Live Version

| Segment | Time |
|---|---:|
| Explain incident | 1 min |
| Inspect before/after artifacts | 3 min |
| Complete failed-control worksheet | 3 min |
| Debrief | 1 min |

## 20-Minute Workshop Version

| Segment | Time |
|---|---:|
| Explain incident feedback loop | 2 min |
| Inspect before artifacts | 5 min |
| Design after controls | 6 min |
| Review training/metrics updates | 4 min |
| Certification questions and debrief | 3 min |

## Facilitation Prompts

Ask:

```text
Where should Claude have been warned?
Where should the PR have asked about logging?
Who should have been routed?
What CI check would catch this?
What test should exist?
What should reviewers check?
What training example is needed?
What metric tracks recurrence?
```

## Strong Closing Line

A mature Claude Code operating model turns incidents into stronger controls.
