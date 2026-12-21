# Context in Copilot

As we saw in the previous unit, a model can only work with what's in its context window. Copilot's answers depend heavily on which code it includes with a request, so it helps to know how that's decided and how to influence it.

## How Copilot Gathers Context

Copilot assembles context for each request from several sources:

- **The editor.** The active file, the current selection and the code around the cursor.
- **The conversation.** Earlier messages in the same chat session.
- **Instructions.** Any custom instructions files that apply.
- **Workspace search.** In chat, especially agent mode, Copilot can search the workspace and read files it judges relevant to the request.
- **What we attach.** Files, folders or symbols we add explicitly.

Copilot chooses from these automatically, based on the request. Its choices are good guesses, not guarantees: it can miss the file that matters or pull in one that doesn't.

## Supplying the Right Context

We get better answers by pointing Copilot at the code that matters instead of hoping it finds it. Attaching a specific file, selecting the relevant code before asking, or naming the class or method in the request all tell Copilot exactly where to look. VS Code's Add Context option in the chat view attaches files and folders directly.

This works better than relying on whatever files happen to be open, because open tabs often include code unrelated to the question, and the code that does matter may not be open at all. A request that says "in `OrderService.calculateTotal`" leaves much less to guesswork than "in the order code."

## Context Window Limits in Large Codebases

Even a large context window holds only a small part of a real codebase. Copilot can't read the whole project for every request, so it works from a selection, and anything outside that selection doesn't exist for the model. Long chat sessions add to the pressure: older messages take up space and eventually get dropped or summarized.

In practice, this means Copilot may not know about a helper that already exists, a convention used elsewhere or a constraint described many messages ago. When a session drifts, starting a new chat with a clear request and the right attachments usually works better than continuing.

## When More Context Makes Things Worse

More context isn't always better. Irrelevant files compete with relevant ones for the model's attention, so a detail that matters can get lost among details that don't. Unrelated code can also mislead the model into following patterns from the wrong part of the project. And everything included counts toward the context window and usage, so a cluttered request costs more and can push out what matters.

The goal is focused context: everything the task needs, and little else.
