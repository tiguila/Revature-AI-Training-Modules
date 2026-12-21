# 005 - AI Testing — Review Questions

Use these questions while you read the notes. Each one points at something worth understanding well enough to talk about on the job.

## Topic 001 - Bias and Fairness Testing

1. Where does bias in an LLM's output come from?
2. What are protected attributes, and why are they the focus of fairness testing?
3. Why can removing a protected attribute from the input fail to remove bias?
4. How does counterfactual testing reveal bias?
5. What do demographic parity and equal opportunity each measure, and why can they disagree?

## Topic 002 - Dataset Audits

6. Why does an imbalanced dataset lead to unfair or unreliable results?
7. Why does label quality matter as much as the amount of data?
8. What does a dataset audit check, and why does provenance matter?
9. What should an audit report contain so others can act on it?

## Topic 003 - Robustness Testing

10. What does robustness testing show that normal functional testing does not?
11. What kinds of input perturbation reveal fragile behavior in an LLM app?
12. Why do models often fail on out-of-distribution inputs?
13. How does stress testing differ from robustness testing?
14. What should a failure log capture so a robustness issue can be reproduced, given that LLM output is nondeterministic?

## Topic 004 - Adversarial Testing and Red Teaming

15. Why can adversarial inputs succeed against an LLM even when they look harmless to a person?
16. How does prompt injection work, and why is it hard to prevent?
17. How does a jailbreak differ from prompt injection?
18. How does red teaming differ from ordinary testing?
19. Why should red team findings be reported rather than only fixed?

## Topic 005 - Expert Evaluation

20. Why do some AI outputs need expert human evaluation instead of automated checks?
21. Why do evaluation rubrics make human judgments more consistent?
22. What are the strengths and risks of using an LLM to judge another LLM's output?
