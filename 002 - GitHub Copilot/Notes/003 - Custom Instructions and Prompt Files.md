# Custom Instructions and Prompt Files

Every project has conventions: a test framework, naming rules, an error-handling style. Copilot doesn't know them unless we tell it. Custom instructions and prompt files let us write that information down once instead of repeating it.

## Repository Custom Instructions

**Repository custom instructions** are a markdown file at `.github/copilot-instructions.md` in the project. Copilot adds its contents to chat requests made in that repository automatically.

```markdown
# Project conventions

- Java 21, Spring Boot. Tests use JUnit 5 and AssertJ.
- Use constructor injection; never field injection.
- Throw custom exceptions from the `exceptions` package; never return null for "not found".
- Use SLF4J for logging.
```

*A short repository instructions file describing conventions that apply to the whole project.*

Instructions produce more consistent results than putting conventions in each prompt, because they're always applied. When we type conventions into prompts, we forget some, word them differently each time or leave them out on quick requests, and the output varies accordingly. An instructions file applies the same rules to every request, and teammates working in the repository get the same behavior.

## What Goes Where

Instructions and prompts carry different kinds of information:

- **Instructions** hold what's true for every request in the project: languages and versions, frameworks, conventions, things to always or never do.
- **Prompts** hold what's specific to the current task: what to build or fix, the relevant code, task-specific constraints.

If we find ourselves typing the same constraint into prompt after prompt, it belongs in the instructions file. If something only applies to one task, putting it in instructions adds it to every unrelated request too. Instructions are sent with each request and count toward the context and usage, so we keep them short.

## Path-Specific Instructions

**Path-specific instructions** apply only to files matching a pattern. They're files named `NAME.instructions.md` in `.github/instructions/`, with an `applyTo` pattern at the top.

```markdown
---
applyTo: "src/test/**"
---
- Name test methods as shouldExpectedBehaviorWhenCondition.
- One logical assertion per test.
```

*Path-specific instructions that apply only when working with files under the test folder.*

They're useful when part of a project follows different rules from the rest, such as tests versus production code, or a TypeScript frontend and a Java backend in the same repository. Rules for one area then stay out of requests about the other.

## Prompt Files

A **prompt file** is a reusable prompt saved as `NAME.prompt.md` in `.github/prompts/`. Unlike instructions, which are applied automatically, a prompt file runs only when we invoke it from chat.

The distinction is simple: instructions describe *how* to work in the project, and prompt files describe a *task* we perform repeatedly, such as "write unit tests for the selected class" or "review this change for security issues." A prompt file saves retyping a carefully worded request and makes the whole team use the same version of it.
