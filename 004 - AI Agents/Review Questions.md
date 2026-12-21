# 004 - AI Agents — Review Questions

Use these questions while you read the notes. Each one points at something worth understanding well enough to talk about on the job.

## Topic 001 - AI Agent Fundamentals

1. How does an AI agent differ from a chat assistant?
2. How does the agent loop of planning, acting and observing work?
3. Why do agents need tools, and what risks come with giving them access to files and the terminal?
4. What kinds of tasks do agents handle poorly, and why?
5. How should the level of autonomy given to an agent match the risk of the task?

## Topic 002 - Code Generation with Agents

6. Why does a clear, scoped task spec matter more for an agent than for a chat prompt?
7. Why does breaking a large task into smaller ones improve agent results?
8. Why should agent changes be reviewed as a diff before they are accepted?
9. How do we decide between refining an agent's output and starting over with a better spec?

## Topic 003 - Test Creation with Agents

10. Why can AI-generated tests pass while failing to catch real bugs?
11. How can we check whether a generated test would catch a real bug?
12. Why do agents tend to test the happy path, and how do we push them toward edge cases?
13. Why is high coverage not proof of good tests?

## Topic 004 - GitHub Copilot Agent Mode

14. How does Agent Mode carry a task from planning through editing and verifying?
15. Why does Agent Mode ask for approval before running terminal commands?
16. How do checkpoints let you recover from an agent's unwanted changes?
17. How do custom instructions shape what Agent Mode does?
