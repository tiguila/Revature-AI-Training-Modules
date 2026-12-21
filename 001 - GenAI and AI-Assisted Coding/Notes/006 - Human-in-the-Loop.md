# Human-in-the-Loop

**Human-in-the-loop (HITL)** means a person reviews, approves or directs an AI system's work at defined points, instead of letting it run unchecked. For AI-assisted coding, it's the set of moments where a developer decides whether the AI's output goes any further.

## Levels of Autonomy

AI coding tools act with different amounts of independence:

| Level | What the tool does | The developer's role |
| :--- | :--- | :--- |
| Suggestion | Proposes a line or block as we type | Accept or ignore each suggestion |
| Chat | Answers questions and proposes code | Read, decide and apply changes ourselves |
| Editing | Changes files directly | Review the changes before keeping them |
| Agent | Plans and carries out multi-step tasks, editing files and running commands | Set the task, approve actions and review the result |

As autonomy increases, the developer's job shifts from writing code to specifying the task and reviewing the result. HITL matters more at the higher levels for two reasons. First, there's more output between our checks, so a mistake can be repeated or built on across many steps before we see it. Second, the tool can take actions, such as running commands, that have effects beyond the code itself.

## Where to Put Approval Checkpoints

We place checkpoints at the moments where a mistake becomes expensive or hard to undo:

- **Before code enters the shared codebase.** Generated code gets reviewed like any other change before it's merged.
- **Before commands that change state.** Installing packages, deleting files, running database migrations or changing configuration all have effects that undoing a file edit won't reverse.
- **Before anything touching security or data.** Authentication, permissions, secrets and production data warrant a careful human look every time.
- **Before deployment.** Once code reaches users, the cost of a defect rises sharply.

Before these points, a mistake costs a quick revert. After them, it can cost much more.

## Knowing When to Intervene

Beyond fixed checkpoints, we stop and take over when the AI's work stops making progress. Common signs:

- it proposes fix after fix for the same failure without resolving it
- it changes files or behavior outside the scope of the task
- it rewrites working code we didn't ask it to touch
- we can no longer explain what the code does or why it changed

At that point, another prompt usually makes things worse. It's better to stop, understand the problem ourselves and either fix it directly or start again with a clearer task. Stopping early also saves usage that would otherwise go to unproductive attempts.

## Accountability

The developer who accepts AI-generated code is accountable for it. The tool can't be: it doesn't own the codebase, take part in reviews or answer for a production incident. This is the same principle as copying code from any outside source: once it's in our commit, we're responsible for understanding it, testing it and maintaining it. Many organizations also have policies on which AI tools may be used and with what code, and following them is part of that responsibility.
