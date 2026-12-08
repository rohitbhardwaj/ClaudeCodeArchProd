# Facilitator Guide — Review the AI-Generated Refactor Kata

## Learning Objective

Participants practice reviewing a “cleaner” AI-generated refactor for hidden behavior changes.

## Setup Script

Say:

```text
Claude was approved to refactor for readability only.
The diff looks cleaner and tests pass.
Your job is to prove whether behavior stayed the same.
```

## 7-Minute Live Version

| Segment | Time |
|---|---:|
| Explain refactor-only scope | 1 min |
| Inspect generated diff | 3 min |
| Complete worksheet | 2 min |
| Debrief | 1 min |

## 20-Minute Workshop Version

| Segment | Time |
|---|---:|
| Review approved plan | 2 min |
| Inspect source and diff | 6 min |
| Complete worksheet | 5 min |
| Write reviewer comments | 4 min |
| Certification questions and debrief | 3 min |

## Facilitation Prompts

Ask:

```text
What behavior was supposed to stay unchanged?
Which guard checks were removed or weakened?
Which tests were deleted?
Which reason code changed?
What characterization tests are missing?
Can this PR merge?
```

## Strong Closing Line

Cleaner code is only better if it preserves behavior.
