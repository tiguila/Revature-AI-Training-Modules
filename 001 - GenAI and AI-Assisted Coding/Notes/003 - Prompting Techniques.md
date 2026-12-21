# Prompting Techniques

Beyond the basic parts of a prompt, three techniques come up constantly: zero-shot, few-shot and chain-of-thought prompting. Each changes what we give the model to work from.

## Zero-Shot Prompting

A **zero-shot** prompt gives the model an instruction with no examples of the expected result. Both prompts in [Writing Effective Prompts](002%20-%20Writing%20Effective%20Prompts.md) are zero-shot.

Zero-shot works well when the task is common and the expected output is unambiguous, such as "write a method that reverses a string in Java." The model has seen many examples of tasks like this during training, so it doesn't need ours. It's also the cheapest option, since the prompt stays short.

## Few-Shot Prompting

A **few-shot** prompt includes a small number of worked examples showing inputs and the outputs we want. The model picks up the pattern from the examples and applies it to the new input.

Examples communicate things that are hard to describe in words: an exact format, a naming convention, a level of detail. That makes few-shot worth the extra tokens when our desired output is specific to us rather than a common standard.

```text
Convert each error to our log format.

Error: user not found, id 42
Log: [WARN] USER_NOT_FOUND id=42

Error: payment declined, order 7781
Log: [ERROR] PAYMENT_DECLINED order=7781

Error: session expired, user 19
Log:
```

*A few-shot prompt: two examples define a log format that would take longer to describe in words.*

Good few-shot examples share a few qualities:

- **Consistent.** Every example follows the same format exactly; the model will copy inconsistencies too.
- **Representative.** They look like the real inputs, including at least one less obvious case if one exists.
- **Few.** Two or three examples usually establish a pattern. More examples add tokens with little extra benefit.

## Chain-of-Thought Prompting

A **chain-of-thought** prompt asks the model to work through the problem step by step before giving its final answer, for example: "First explain how you'll approach this, then write the code."

This helps because of how generation works. Each token the model produces is chosen based on everything before it, including its own earlier output. When the model writes out intermediate steps, those steps become context for the final answer, so it has its own reasoning to build on. Without them, it has to jump straight to a conclusion. The effect is strongest on multi-step problems: tricky logic, algorithms, or tracing why a piece of code misbehaves.

Chain-of-thought has costs and limits:

- **More tokens.** The reasoning is extra output, which uses more of our allowance and takes longer.
- **Reasoning can still be wrong.** Written-out steps can contain mistakes and still sound convincing. They make errors easier to spot, but they aren't proof of correctness.
- **Wasted on simple tasks.** For a common, single-step task, the extra steps add cost without improving the answer.

Some models perform this kind of reasoning internally before answering. We'll look at those in the AI Enhanced Workflow unit.

## Choosing a Technique

We start simple and add only what the task needs:

| Situation | Technique |
| :--- | :--- |
| Common task, standard output | Zero-shot |
| Output must follow our own format or convention | Few-shot |
| Multi-step logic or analysis where errors are likely | Chain-of-thought |

The techniques combine freely; a prompt can include examples and also ask for step-by-step reasoning. The question in each case is whether the extra tokens buy a better answer.
