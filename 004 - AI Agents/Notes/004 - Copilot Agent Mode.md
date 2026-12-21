# Copilot Agent Mode

**Agent mode** is Copilot's agent, available from the chat view in VS Code. Everything from the earlier files in this unit applies to it; this file covers how it works in practice.

## The Agent Mode Workflow

We give agent mode a task in the chat view, and it runs the agent loop in our workspace:

1. It searches and reads the files it judges relevant.
2. It edits files to make the change.
3. It runs commands, such as a build or the tests, to check its work, asking for approval first.
4. It reads the results and fixes problems, repeating until it considers the task done.
5. It summarizes what it changed, and we review the edits before keeping them.

Each of those steps uses model work, so a single agent task can use much more of the allowance than an Ask-mode question. On Copilot Free, a clear, scoped spec isn't just good practice; it's what keeps a task from using up the month's requests.

## Approving Terminal Commands

By default, agent mode asks for our approval before running a terminal command. The reason is that commands have effects beyond the files in our editor. A command can install packages, delete files, modify a database, change system settings or send data over the network, and those effects can't be undone by reverting a file.

The approval prompt is a human-in-the-loop checkpoint. Before approving, we read the command and make sure we understand what it does. VS Code lets us approve commands automatically by rule, but we keep that to safe, read-only commands, such as running tests, and leave anything destructive or unfamiliar requiring approval.

## Checkpoints and Undo

Agent mode records **checkpoints** as it works: snapshots of the workspace files and chat at each request. If the agent takes the task in the wrong direction, we can restore an earlier checkpoint, putting the files back as they were before that request, and try again with a better prompt.

Checkpoints only cover files in the workspace. They don't reverse terminal commands that already ran, packages installed, database changes or anything sent to an external service. That limit is exactly why commands get an approval step while file edits don't need one: file edits can be rolled back, commands often can't. Committing work to version control before starting an agent task gives a second, more reliable way back.

## Instructions in Agent Mode

The custom instructions from the GitHub Copilot unit apply in agent mode too, and they matter more here. In chat, we read every response before using it, so we can correct drift from conventions as we go. In agent mode, the agent may write many files before we look, and every one follows whatever conventions it assumed.

Good instructions mean the agent's changes follow the project's test framework, naming and patterns from the first edit. They can also guide how it works, for example telling it which command runs the tests, or to keep changes within the scope it was given.
