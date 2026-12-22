# Revature AI Training Modules

Training material for using generative AI as a working developer: how LLMs behave, how to prompt them for code, how to review what they produce, how to work with GitHub Copilot and AI agents, and how to test LLM-powered applications for bias, robustness and security.

The modules are written for associates who already know Java and TypeScript. Code examples and labs use those languages.

## Before You Start

- **GitHub Copilot Free** is the only AI tool used across the modules. Nothing here requires a paid plan.
- Copilot Free has a limited monthly allowance for chat and agent requests, so the exercises use as few prompts as possible. Don't rerun prompts just to compare outputs.
- The labs need **JDK 21+**, **Maven 3.9+** and **VS Code 1.116+**. Each lab's README lists its own setup.

## How Each Module Is Organized

| Folder or file | What it holds |
|---|---|
| `Notes/` | Short reference notes, one file per topic, read in order |
| `Review Questions.md` | Comprehension questions covering the module's topics |
| `Exercises.md` | The plan for the module's hands-on work |
| `Labs/` | Runnable lab projects with step-by-step READMEs |

Not every module has every part. Module 003, for example, is notes only.

## Modules

Work through the modules in order: each one builds on the last.

### [001 - GenAI and AI-Assisted Coding](001%20-%20GenAI%20and%20AI-Assisted%20Coding)

The foundation for everything after it. Covers how LLMs work (tokens, context windows, nondeterminism, hallucination), how to structure a prompt for code, and the main prompting techniques: zero-shot, few-shot and chain-of-thought. The second half is about owning AI output: reviewing generated code for common defects, refactoring it safely behind tests, and keeping a human in the loop.

- **Labs:** Prompting for Code; Reviewing and Refactoring AI-Generated Code

### [002 - GitHub Copilot](002%20-%20GitHub%20Copilot)

Hands-on use of Copilot in VS Code. Covers setup and checking your remaining usage, inline completions, and when to use Ask, Edit or Agent mode. Then shows how to make Copilot's output consistent with repository custom instructions and prompt files, and how Copilot chooses context and how to give it the right context.

- **Labs:** Working with Copilot

### [003 - AI Enhanced Workflow](003%20-%20AI%20Enhanced%20Workflow)

Two techniques that improve any AI-assisted work: assigning the model a role (personas, system prompts, reviewer roles), and choosing a model, including reasoning versus fast models, context window size and working within usage limits.

### [004 - AI Agents](004%20-%20AI%20Agents)

Moves from chat assistants to agents that plan, act and observe on their own. Covers the agent loop and tool use, writing scoped task specs, reviewing agent changes as diffs, generating tests that actually catch bugs, and working with Copilot Agent Mode: approving terminal actions and recovering with checkpoints.

- **Labs:** Working with Agent Mode

### [005 - AI Testing](005%20-%20AI%20Testing)

Testing LLM-powered applications rather than ordinary code. Covers bias and fairness testing with counterfactuals and fairness metrics, dataset audits, robustness and stress testing, adversarial testing including prompt injection and red teaming, and an introduction to expert human evaluation and LLM-as-judge.

## Planning Document

[Blueprint.md](Blueprint.md) is the signed-off plan for the subject: every topic, its level and key concepts, seed review questions, and the decisions behind the structure.
