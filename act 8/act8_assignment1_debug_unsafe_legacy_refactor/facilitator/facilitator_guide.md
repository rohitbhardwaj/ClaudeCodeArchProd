# Facilitator Guide — Debug the Unsafe Legacy Refactor

## Learning Objective

Participants identify when a Claude-assisted modernization refactor has accidentally changed behavior.

## Setup Script

Say:

```text
Claude was asked to clean legacy code.
The PR looks cleaner and compiles.
But production behavior changed.
Your job is to decide whether this is safe modernization or an unsafe rewrite.
```

## 7-Minute Live Version

| Segment | Time |
|---|---:|
| Explain scenario | 1 min |
| Inspect generated diff | 3 min |
| Complete review worksheet | 2 min |
| Debrief | 1 min |

## 20-Minute Workshop Version

| Segment | Time |
|---|---:|
| Review approved refactor-only plan | 2 min |
| Inspect source and generated diff | 6 min |
| Complete worksheet | 5 min |
| Write reviewer comments | 4 min |
| Certification questions and debrief | 3 min |

## Facilitation Prompts

Ask:

```text
What behavior was supposed to remain unchanged?
Which validation rules changed?
Was duplicate handling preserved?
Was retry behavior preserved?
Did support-facing error codes change?
Did logging contracts change?
Were characterization tests present?
Can this PR merge?
```

## Strong Closing Line

Modernization is not permission to change behavior accidentally.
