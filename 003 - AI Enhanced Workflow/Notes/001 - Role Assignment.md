# Role Assignment

**Role assignment**, or role prompting, means telling the model who to act as: "You are a security reviewer," or "Act as a senior Java developer reviewing a junior's pull request." It's a small addition to a prompt that changes the focus of the answer.

## How a Role Changes the Output

A role works as compact context. "Security reviewer" implies a whole set of priorities, such as injection, authentication and data exposure, without our listing them. The model has seen a great deal of writing from people in those roles, so naming one steers it toward the concerns, vocabulary and level of detail typical of that role.

The same code reviewed under different roles gets different answers:

```text
You are a security reviewer. Review this method and list only security issues,
most serious first.
```

*A role prompt that narrows the review to security concerns.*

```text
You are a mentor reviewing code from a developer new to Java. Point out the two
most important improvements and explain why each matters.
```

*A role prompt that shifts the same review toward teaching.*

A role doesn't give the model knowledge it lacks. It changes what the model pays attention to and how it presents the answer.

## Personas and Their Blind Spots

A **persona** is a more detailed role, with priorities, audience or constraints spelled out. The more specific the persona, the more focused the answer, and the more it leaves out. A model told to act as a performance reviewer will concentrate on performance and may say nothing about an obvious security flaw, because that falls outside the role it was given.

That's the trade-off with any role: focus comes at the cost of coverage.

## System Prompts

A **system prompt** is a set of instructions supplied separately from the user's messages, which the model treats as standing guidance for the whole conversation. Applications built on LLMs use system prompts to set the model's role and rules before any user message arrives.

The difference from a role in an ordinary prompt is scope and persistence. A role in a prompt applies to that request and can fade as the conversation moves on. A system prompt applies throughout and takes priority as the application's baseline. In Copilot, we don't edit the system prompt directly, but custom instructions play a similar part: they're applied to every request as standing guidance.

## Reviewing with More Than One Role

Since each role narrows the model's focus, reviewing the same code with two or three different roles covers more ground than one general review. A general "review this code" prompt tends to produce a mix of shallow comments. Separate passes as, say, a security reviewer and a maintainability reviewer each go deeper in their own area.

Each pass is a separate request, so we reserve this for code where the extra coverage is worth the usage, such as code handling authentication, payments or user data.
