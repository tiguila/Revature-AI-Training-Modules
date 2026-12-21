# 001 - GenAI and AI-Assisted Coding — Review Questions

Use these questions while you read the notes. Each one points at something worth understanding well enough to talk about on the job.

## Topic 001 - Prompt Engineering for Developers

1. How does an LLM generate text, and why does that make its code plausible rather than guaranteed correct?
2. What is a token, and why do token counts matter when working with an LLM?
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
