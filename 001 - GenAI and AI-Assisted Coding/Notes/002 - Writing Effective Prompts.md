# Writing Effective Prompts

A **prompt** is everything we send the model to describe what we want. Because the model fills any gap with whatever is most common in its training, a vague prompt gets a generic answer. Prompt engineering for developers is mostly about closing those gaps.

## The Parts of a Good Prompt

Most useful prompts contain four parts:

- **Task.** What we want done, stated directly: "Write a method that...", "Explain why...", "Find the bug in...".
- **Context.** What the model can't know on its own: the language and version, the relevant code, the framework, how the result will be used.
- **Constraints.** Rules the answer must follow: no new dependencies, keep the existing method signature, handle empty input, follow a naming convention.
- **Output format.** What shape the answer should take: only the code, a single method, a JSON object, a short list of issues.

Each part narrows the range of answers the model is likely to produce. Without context, the model guesses the language version and framework. Without constraints, it picks the most common approach, which may not fit our codebase. Without an output format, it often wraps the code in explanation we then have to strip out.

```text
Write a function to validate an email.
```

*A vague prompt: the model has to guess the language, the rules and what to return.*

```text
Write a TypeScript function isValidEmail(value: string): boolean.
It's used to validate a sign-up form before submission.
Constraints: no external libraries; return false for empty or whitespace-only input;
only check for one "@" with text on both sides and a "." in the domain part.
Return only the function, with no explanation.
```

*The same request with task, context, constraints and output format spelled out.*

The second prompt is longer, but it's far more likely to produce something we can use on the first attempt.

## Prompting Is Iterative

We rarely get exactly what we need from the first prompt. The first response is a draft that shows us what we left unsaid: a missing constraint, an assumption the model made, a format we didn't specify.

The productive way to iterate is to **refine the prompt**, not to repeat it. Rerunning the same prompt only gives us a different random draft. Instead, we look at what was wrong and add what would have prevented it: "Use the existing `UserRepository` rather than writing SQL directly," or "Don't change the method signature." Follow-ups in the same conversation build on the context already there, so a short correction is often enough.

On a limited plan, every request counts. Spending an extra minute on a well-specified first prompt usually saves several follow-up requests.
