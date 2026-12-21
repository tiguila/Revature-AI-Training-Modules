# What AI Agents Are

An **AI agent** is an LLM-based system that carries out a task in multiple steps, using tools to act and checking the results as it goes. Where a chat assistant answers, an agent does.

## Agents Versus Chat Assistants

With a chat assistant, each request gets one response. The assistant proposes code or an explanation, and we decide what to do with it: copy the code, run it, report back what happened. We're the ones taking every action.

An agent takes those actions itself. Given a task like "add input validation to the signup endpoint and make sure the tests pass," it can read the relevant files, edit them, run the tests, read the failures and fix them, continuing until the task is done or it gets stuck. The difference isn't a smarter model; it's that the model can act on its environment and see what happened.

## The Agent Loop

Agents work in a repeating cycle, often called the **agent loop**:

1. **Plan.** Based on the task and what it knows so far, the model decides on the next step.
2. **Act.** It calls a tool: reads a file, edits code, runs a command.
3. **Observe.** The tool's result, such as file contents, a compiler error or test output, is added to the model's context.

The loop repeats, with each observation informing the next plan, until the model judges the task complete. This is what lets an agent recover from its own mistakes: a failing test is just another observation that shapes the next step.

## Tools

On its own, an LLM can only produce text. **Tools** are what connect it to the world: functions the agent can call to read and write files, search the codebase, run terminal commands or fetch information. The model decides which tool to call and with what input; the agent's software runs the tool and returns the result.

Tools are also where the risk lies. An agent with file access can modify or delete code. An agent with terminal access can install packages, change configuration, delete files or run anything the shell allows. Since the model can misunderstand the task or follow misleading instructions it reads along the way, every tool it's given is something it can misuse. This is why agent tools ask for approval before risky actions, and why the human-in-the-loop checkpoints from the first unit matter most here.

## What Agents Handle Poorly

Agents work best on tasks that are well defined and checkable. They struggle with:

- **Vague or open-ended goals.** Without a clear finish line, an agent may stop too early or keep changing things.
- **Tasks needing knowledge it can't reach.** Business rules, team decisions and undocumented reasons behind existing code aren't in the codebase for it to find.
- **Large, sprawling changes.** The more files and steps involved, the more context it has to hold, and the more likely an early mistake gets built on.
- **Judgment calls.** Trade-offs about architecture, user experience or risk need a person who understands the wider situation.
- **Results that can't be checked automatically.** Without tests or a build to observe, the loop has nothing to correct itself against.

## Matching Autonomy to Risk

We give an agent as much autonomy as the task's risk allows. A low-risk task, such as adding tests in a scratch branch, can run with light supervision. A task touching authentication, data or deployment configuration calls for approving each action and reviewing every change closely.

The cost of a mistake guides the setting. If an error would be cheap to spot and undo, more autonomy saves time. If it would be expensive or hard to reverse, we keep the agent on a short leash.
