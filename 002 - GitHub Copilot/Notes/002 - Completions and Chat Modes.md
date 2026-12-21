# Completions and Chat Modes

Copilot works in two main ways: inline completions as we type, and a chat view where we make requests. Within chat, the mode we pick determines what Copilot is allowed to do.

## Inline Completions

**Inline completions** are suggestions that appear in the editor as we type, shown as faded text we can accept with Tab or ignore. Copilot bases them on the code around the cursor and other open files.

Completions fit when we already know what we're writing and want to type less: finishing a line, filling in a familiar pattern, writing a test similar to the one above it. They stay out of the way and cost no chat allowance. They're a poor fit for anything that needs explanation or a decision, since there's no way to give instructions beyond the code itself.

## Chat

The chat view is where we describe a task in words. It suits questions, explanations, and changes that need instructions. Chat has several **modes**, and the difference between them is what Copilot is permitted to do:

| Mode | What it can do |
| :--- | :--- |
| **Ask** | Answers questions and researches the codebase using read-only tools. It can't edit files or run commands. |
| **Plan** | Researches a task and writes an implementation plan for us to review. It makes no code changes until we approve the plan. |
| **Agent** | Carries out a task: edits files, runs commands and checks the result, asking for approval before actions such as running terminal commands. |

Older versions of Copilot also had an **Edit** mode, which made file changes we reviewed but didn't run commands. It's now deprecated in VS Code, and agent mode covers the same work. We may still see it mentioned in older guides.

Agent mode gets its own detailed treatment in the AI Agents unit.

## Choosing a Mode

We pick the least capable mode that can do the job:

- **Ask** when we want to understand something: how a piece of code works, why an error occurs, which approach fits.
- **Plan** when the task is large or unclear and we want to agree on the approach before anything changes.
- **Agent** when we want changes made, and the task is clear enough to hand off.
- **Inline completions** when we're already writing the code ourselves.

Choosing the least capable mode keeps us in control: Ask can't change anything, so there's nothing to review or undo. It also saves allowance, since agent tasks use far more model work than a single question.
