# How LLMs Work

Every AI coding tool we use in this course is built on a **large language model (LLM)**. We don't need to know how one is trained, but a few facts about how it produces output explain most of the behavior we'll see: why answers vary, why they're sometimes wrong, and why the amount of text we send matters.

## Generating Text One Token at a Time

An LLM is trained on a very large body of text, including a lot of source code. From that training it learns which pieces of text tend to follow which. When we send a prompt, the model produces its response one small piece at a time, each time choosing a likely next piece given everything before it.

That's the key to understanding AI-generated code. The model produces code that *looks like* code that would plausibly follow our prompt. It doesn't compile the code, run it or check it against documentation as it writes. Plausible and correct often overlap, which is why these tools are useful, but nothing in the process guarantees they do.

## Tokens

The pieces a model reads and writes are called **tokens**. A token is a chunk of text: a common word is often a single token, while a long or unusual word, a variable name or a run of punctuation may be split into several. Code tends to use more tokens than plain prose of the same length, since symbols and identifiers break into small pieces.

Token counts matter for two reasons:

- **Limits.** How much a model can take in at once is measured in tokens (see the context window below).
- **Usage.** Tools meter usage by the work the model does, which grows with the tokens sent and generated. On a limited plan such as Copilot Free, long prompts, large attached files and long responses all use up the allowance faster.

## Nondeterminism

The same prompt can produce different outputs from one run to the next. When choosing each next token, the model usually doesn't take the single most likely option every time; it **samples** from several likely options. Small differences early in a response then lead to different paths later. Differences in context, such as which files are open or what came earlier in the conversation, change the output too.

This **nondeterminism** has practical consequences. We can't rerun a prompt to confirm an answer was right, because a second run isn't a check, just another draft. And we can't count on getting the same code twice, so each output gets reviewed on its own merits.

## Hallucination

A **hallucination** is output that is fluent and confident but false. It follows from how generation works: the model produces what is likely given its training, and it has no separate step that checks whether a fact is true. When the training data doesn't settle a question, the model still produces a plausible-sounding answer.

In code, hallucinations usually look like:

- methods or classes that don't exist, often with names that sound right
- real methods called with the wrong parameters or return types
- packages or library versions that were never published
- configuration options that a tool doesn't support

```java
List<String> names = new ArrayList<>(List.of("Ada", "Grace", "Linus"));
names.sortDescending(); // no such method on java.util.List
```

*A hallucinated call: `sortDescending()` reads naturally but doesn't exist on `List`, so this won't compile.*

A related source of errors is the model's **training cutoff**. A model only knows what was in its training data, so it may suggest library versions or APIs that have since been deprecated or changed. We'll look at how to catch both problems in [Reviewing AI-Generated Code](004%20-%20Reviewing%20AI-Generated%20Code.md).

## The Context Window

The **context window** is the maximum number of tokens a model can consider in a single request. Everything has to fit inside it: our prompt, any files or code the tool attaches, the earlier turns of the conversation and the model's response.

Anything outside the context window doesn't exist for the model. It can't see a file we didn't include, and it doesn't remember previous sessions; the only "memory" it has is whatever the tool sends with the current request. In a long conversation, tools have to drop or summarize older turns to stay within the limit, so details we gave early on can quietly stop influencing the answers.

This is why giving the model the *right* context matters more than giving it *more* context. Relevant code and constraints help; unrelated files take up room and use tokens without improving the answer.
