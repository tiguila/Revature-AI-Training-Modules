# 001 - GenAI and AI-Assisted Coding — Review Questions

Use these questions while you read the notes. Each one points at something worth understanding well enough to talk about on the job.

## Topic 001 - Prompt Engineering for Developers

1. How does an LLM generate text, and why does that make its code plausible rather than guaranteed correct?
- An LLM generates text using a probabilistic process called next-token prediction. It is trained on large amounts of text and code, allowing it to learn patterns and relationships between tokens. A token is a small unit of text, such as a word or part of a word. When generating a response, the model uses the context of the previously generated tokens to calculate the probability of what token should come next. It then selects a token based on these probabilities and repeats the process to generate a complete response.

- Because an LLM generates code by predicting likely token sequences based on patterns learned during training, the code may look realistic and follow common programming conventions. However, probability does not guarantee correctness. The generated code may contain logical errors, bugs, or incorrect assumptions, even if it appears reasonable. Therefore, LLM-generated code should be reviewed and tested rather than automatically assumed to be correct.

2. What is a token, and why do token counts matter when working with an LLM?
- A token is a unit of text that an LLM processes when reading or generating information. A token can be a whole word, part of a word, a character, or punctuation. Token counts matter because LLMs have limits on how many tokens they can process and generate at one time. These limits are known as context window limits. If a conversation or input exceeds the model's token limit, some information may need to be removed or shortened. Token counts also matter because they can affect the cost and processing time of using an LLM, especially when working with large prompts or generating lengthy responses.


3. Why can the same prompt produce different outputs from an LLM?
4. Why do LLMs hallucinate, and what does that mean for code they generate?
5. How does the context window limit what a model can take into account?
6. Why does giving context, constraints and an expected output format improve a prompt?
7. Why is prompting usually an iterative process rather than a single attempt?

## Topic 002 - Prompting Techniques

8. How does few-shot prompting differ from zero-shot prompting, and when is it worth the extra tokens?
9. What makes a good set of few-shot examples?
10. Why can asking a model to reason step by step improve its answer?
11. What are the costs and limits of chain-of-thought prompting?
12. How do you decide which prompting technique fits a task?

## Topic 003 - Reviewing AI-Generated Code

13. Why must AI-generated code be reviewed as carefully as code from a person?
14. What kinds of defects are common in AI-generated code, and why do they occur?
15. How can a reviewer confirm that the APIs used in generated code exist and behave as assumed?
16. Why does AI-generated code often use outdated libraries or patterns?
17. Why can AI-generated code introduce security flaws, and what should a reviewer look for?
18. How do tests help verify AI-generated code, and what can they miss?

## Topic 004 - Refactoring AI-Generated Code

19. Why should tests be in place before refactoring AI-generated code?
20. Why should AI-generated code be refactored in small steps rather than all at once?
21. Why does AI-generated code often drift from a codebase's existing conventions?
22. Why is code that works not necessarily readable enough to merge?
23. Why does AI-generated code often contain duplication, and why does that matter for maintenance?

## Topic 005 - Human-in-the-Loop

24. What is human-in-the-loop, and why does it matter more as AI tools act more autonomously?
25. How do levels of autonomy, from suggesting code to acting on their own, change the role of the developer?
26. Where in a development workflow should a human approve AI output, and why there?
27. When should a developer stop and intervene in an AI-assisted task rather than keep prompting?
28. Who is accountable for code an AI tool produced?
