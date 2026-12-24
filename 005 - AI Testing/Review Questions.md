005 - AI Testing — Review Questions

Use these questions while you read the notes. Each one points at something worth understanding well enough to talk about on the job.

Topic 001 - Bias and Fairness Testing

1. Where does bias in an LLM's output come from?

Bias in an LLM can come from the data used to train it, the way the model is designed, and the instructions provided by users.

Common sources include:

- Training data: Historical information may contain stereotypes, discrimination, or unequal representation.
- Data imbalance: Some groups or perspectives may be represented more than others.
- Model design: Training and optimization decisions can influence how the model responds.
- Prompting: Instructions can unintentionally encourage biased assumptions or responses.

Key takeaway: LLM bias can originate from training data, model development, and user instructions. Testing is necessary to identify and reduce unfair outputs.

2. What are protected attributes, and why are they the focus of fairness testing?

Protected attributes are personal characteristics that are legally or ethically important when evaluating discrimination and fairness.

Examples include:

- Race or ethnicity.
- Gender.
- Age.
- Disability status.
- Religion.
- National origin.

They are important because AI systems may produce unfair decisions or different outcomes based on these characteristics.

For example, an AI hiring system should not unfairly disadvantage qualified candidates because of their gender or ethnicity.

Key takeaway: Protected attributes are characteristics that require particular attention during fairness testing to help prevent discrimination and unequal treatment.

3. Why can removing a protected attribute from the input fail to remove bias?

Removing a protected attribute does not necessarily eliminate bias because other information in the input may indirectly reveal that characteristic.

These are known as proxy variables.

For example:

- A postal code may indirectly indicate someone's ethnicity or socioeconomic background.
- A person's employment history may reflect historical inequalities.
- Educational information may correlate with demographic characteristics.

An AI model can use these indirect relationships when generating predictions, even when the protected attribute itself is removed.

Key takeaway: Removing protected attributes does not guarantee fairness because other input variables can act as proxies and preserve existing biases.

4. How does counterfactual testing reveal bias?

Counterfactual testing evaluates whether an AI system produces different results when a protected attribute changes while other relevant information remains the same.

For example, a hiring model could evaluate two otherwise identical candidate profiles where only the candidate's gender differs.

If the model produces significantly different evaluations, this may indicate potential gender bias.

The process generally involves:

1. Creating an original input.
2. Changing one protected attribute.
3. Keeping other relevant information constant.
4. Comparing the model's outputs.
5. Investigating any unexplained differences.

Key takeaway: Counterfactual testing helps identify potential bias by checking whether changing a protected attribute alone affects the model's output.

5. What do demographic parity and equal opportunity each measure, and why can they disagree?

Demographic parity and equal opportunity are fairness metrics used to evaluate different aspects of an AI system.

Demographic parity:

Measures whether different demographic groups receive positive outcomes at similar rates.

For example, a hiring model would aim to select similar proportions of candidates from different demographic groups.

Equal opportunity:

Measures whether qualified individuals from different demographic groups have similar chances of receiving a positive outcome.

For example, equally qualified candidates should have similar selection rates regardless of their demographic group.

They can disagree because they measure different things:

- Demographic parity focuses on overall positive outcome rates.
- Equal opportunity focuses on positive outcomes among individuals who actually qualify.

If different groups have different distributions of qualifications, the two metrics may produce conflicting results.

Key takeaway: Demographic parity compares overall positive outcome rates, while equal opportunity compares positive outcome rates among qualified individuals. A system can satisfy one metric without satisfying the other.

Topic 002 - Dataset Audits

6. Why does an imbalanced dataset lead to unfair or unreliable results?

An imbalanced dataset contains significantly different amounts of data across groups, categories, or outcomes.

This can cause an AI model to perform better for groups that are heavily represented while producing less reliable results for underrepresented groups.

For example, a facial recognition system trained mostly on images of one demographic group may perform less accurately on other groups.

Common consequences include:

- Poor performance on underrepresented groups.
- Higher error rates for certain populations.
- Predictions that favor majority groups.
- Reduced reliability across different situations.

Key takeaway: Dataset imbalance can cause models to learn uneven patterns, resulting in unreliable predictions and unfair outcomes for underrepresented groups.

7. Why does label quality matter as much as the amount of data?

Labels tell a model what the correct outcome or classification should be during supervised training.

Even a large dataset can produce poor results if its labels are inaccurate, inconsistent, or biased.

For example, if historical hiring data incorrectly labels qualified candidates as unsuitable, a model may learn and reproduce those incorrect decisions.

Good label quality requires:

- Accurate classifications.
- Consistent labeling standards.
- Clear definitions of categories.
- Appropriate human review.
- Identification of potentially biased labels.

Key takeaway: More data does not automatically produce a better model. Accurate and consistent labels are essential because models learn from the examples and outcomes they are given.

8. What does a dataset audit check, and why does provenance matter?

A dataset audit examines the quality, composition, and suitability of data used to train or evaluate an AI system.

It typically checks:

- Representation: Whether different groups are adequately represented.
- Data quality: Whether information is accurate, complete, and consistent.
- Labels: Whether classifications are correct and reliable.
- Bias: Whether the dataset contains historical or demographic inequalities.
- Privacy: Whether personal or sensitive information is handled appropriately.
- Duplicates: Whether repeated records distort the dataset.

Provenance refers to where the data originated, how it was collected, and how it was processed or modified.

It matters because developers need to understand whether the data is trustworthy, legally obtained, appropriate for its intended use, and potentially affected by historical biases.

Key takeaway: A dataset audit checks data quality, representation, fairness, and privacy. Provenance establishes where the data came from and helps determine whether it can be trusted.

9. What should an audit report contain so others can act on it?

A useful dataset audit report should clearly explain what was examined, what problems were discovered, and what actions are recommended.

It should include:

- Dataset description: Source, purpose, size, and collection method.
- Audit methodology: Checks and measurements performed.
- Findings: Identified quality issues, imbalances, and potential biases.
- Evidence: Statistics, examples, and supporting measurements.
- Impact: How the findings could affect model performance or fairness.
- Recommendations: Specific actions to address identified problems.
- Limitations: Areas that could not be fully evaluated.

Key takeaway: An audit report should provide clear evidence, explain the potential impact of problems, and recommend practical steps that developers and stakeholders can take.

Topic 003 - Robustness Testing

10. What does robustness testing show that normal functional testing does not?

Functional testing checks whether an application behaves correctly under expected conditions.

Robustness testing examines whether the application continues to behave reliably when inputs or operating conditions change unexpectedly.

For example, functional testing might verify that an LLM correctly answers a normal question, while robustness testing checks how it responds to:

- Misspelled or incomplete prompts.
- Unexpected input formats.
- Very long requests.
- Conflicting instructions.
- Unusual or unfamiliar questions.

Key takeaway: Functional testing checks expected behavior, while robustness testing evaluates how well a system handles unexpected inputs and challenging conditions.

11. What kinds of input perturbation reveal fragile behavior in an LLM app?

Input perturbation involves making small changes to an input to determine whether those changes cause unexpected differences in the model's output.

Useful perturbations include:

- Spelling changes: Introducing typos or grammatical errors.
- Formatting changes: Changing capitalization, spacing, or punctuation.
- Paraphrasing: Expressing the same question using different wording.
- Input length: Adding unnecessary information or increasing prompt length.
- Noise: Including irrelevant text or unusual characters.
- Instruction changes: Introducing ambiguous or conflicting requirements.

For example, a customer support chatbot should ideally provide consistent answers when the same question is phrased in slightly different ways.

Key takeaway: Input perturbation helps identify whether an LLM is overly sensitive to small changes in wording, formatting, or input structure.

12. Why do models often fail on out-of-distribution inputs?

Out-of-distribution inputs are inputs that differ significantly from the data or patterns a model encountered during training.

Models can struggle with these inputs because they may not have learned the patterns needed to interpret unfamiliar situations correctly.

Examples include:

- Unusual combinations of information.
- New terminology or unfamiliar concepts.
- Unexpected data formats.
- Situations outside the model's training experience.
- Inputs that differ significantly from normal application usage.

As a result, the model may produce incorrect answers, unreliable predictions, or unexpected behavior.

Key takeaway: Models can fail on out-of-distribution inputs because they are being asked to handle situations that differ from the patterns they learned during training.

13. How does stress testing differ from robustness testing?

Stress testing and robustness testing both evaluate system reliability, but they focus on different problems.

Robustness testing:

- Evaluates how well a system handles unusual or modified inputs.
- Checks consistency under unexpected conditions.
- Focuses on the quality and reliability of model behavior.

Stress testing:

- Evaluates system behavior under heavy workloads.
- Tests resource limits and system capacity.
- Identifies performance bottlenecks and failures under pressure.

For example:

- Robustness testing checks whether a chatbot handles confusing or misspelled questions correctly.
- Stress testing checks whether the chatbot continues operating when thousands of users submit requests simultaneously.

Key takeaway: Robustness testing focuses on handling unusual inputs, while stress testing focuses on handling heavy workloads and resource demands.

14. What should a failure log capture so a robustness issue can be reproduced, given that LLM output is nondeterministic?

LLM outputs can vary even when the same prompt is submitted multiple times. Therefore, failure logs should capture enough information to understand and investigate the conditions that caused a problem.

A useful failure log should include:

- Input: The exact prompt or request that caused the issue.
- Output: The model's generated response.
- Model information: Model name and version.
- Configuration: Relevant settings, such as temperature and token limits.
- Context: Relevant conversation history and additional input.
- Environment: Application version and relevant system details.
- Timestamp: When the failure occurred.
- Expected behavior: What the system should have produced.
- Actual behavior: What went wrong.
- Reproduction attempts: Whether the issue occurred again and under what conditions.

Because outputs are nondeterministic, recording the exact configuration and input helps reproduce the conditions, even if the exact response cannot always be reproduced.

Key takeaway: Failure logs should capture the complete input, output, model configuration, and environment so developers can investigate and reproduce robustness issues as reliably as possible.

Topic 004 - Adversarial Testing and Red Teaming

15. Why can adversarial inputs succeed against an LLM even when they look harmless to a person?

Adversarial inputs are deliberately designed to exploit weaknesses in how an AI system processes information.

They can succeed because an LLM interprets text based on learned patterns and instructions rather than understanding intent exactly as a human would.

An input may appear harmless but contain:

- Hidden or misleading instructions.
- Conflicting requests.
- Carefully structured wording.
- Indirect attempts to override existing instructions.
- Content designed to manipulate the model's behavior.

These inputs can cause the model to ignore intended restrictions or produce unexpected responses.

Key takeaway: Adversarial inputs exploit weaknesses in how models interpret instructions. Text that looks harmless to a person can still cause an AI system to behave incorrectly.

16. How does prompt injection work, and why is it hard to prevent?

Prompt injection occurs when malicious or untrusted instructions are included in content that an LLM processes, potentially causing it to ignore or conflict with its original instructions.

For example, an AI application might summarize an external document containing instructions that attempt to redirect the model away from its intended task.

It is difficult to prevent because:

- LLMs process both trusted instructions and ordinary text using the same language-processing mechanism.
- Malicious instructions can be disguised as normal content.
- External documents and websites may contain untrusted instructions.
- Models may not consistently distinguish trusted instructions from untrusted content.

Protection requires multiple safeguards, including:

- Clearly separating trusted instructions from untrusted content.
- Limiting tool permissions.
- Validating inputs and outputs.
- Requiring approval for sensitive actions.
- Avoiding unnecessary access to private information.

Key takeaway: Prompt injection attempts to manipulate an LLM through untrusted instructions. Because models process instructions and ordinary text together, preventing it requires multiple layers of security rather than relying on prompts alone.

17. How does a jailbreak differ from prompt injection?

Both attacks attempt to manipulate an AI model, but they generally target different aspects of its behavior.

Jailbreak:

- Attempts to bypass the model's safety restrictions.
- Tries to make the model produce responses it would normally refuse.
- Primarily targets the model's safety and behavioral boundaries.

Prompt injection:

- Introduces malicious instructions into the model's context.
- Attempts to override or redirect its intended instructions.
- Can target applications that process external content or use tools.

Key takeaway: A jailbreak attempts to bypass a model's safety restrictions, while prompt injection attempts to manipulate its instructions through untrusted content.

18. How does red teaming differ from ordinary testing?

Ordinary testing checks whether a system works correctly under expected conditions and known scenarios.

Red teaming takes a more adversarial approach by deliberately looking for weaknesses that could be exploited.

Ordinary testing:

- Checks expected functionality.
- Verifies requirements and acceptance criteria.
- Identifies common bugs and failures.
- Uses planned test scenarios.

Red teaming:

- Searches for security weaknesses.
- Examines unexpected and adversarial situations.
- Challenges safety restrictions and system boundaries.
- Evaluates how the system behaves under deliberate manipulation.

Key takeaway: Ordinary testing checks whether a system works as intended, while red teaming actively tries to discover ways the system could fail or be exploited.

19. Why should red team findings be reported rather than only fixed?

Red team findings should be documented because fixing an individual problem does not automatically address the underlying weakness.

Reporting findings helps organizations:

- Understand what went wrong.
- Identify the root cause of vulnerabilities.
- Track unresolved security risks.
- Prioritize improvements.
- Prevent similar problems in other systems.
- Provide evidence for future audits and security reviews.

Reports should include the issue, its potential impact, supporting evidence, and recommended improvements.

Key takeaway: Documenting red team findings creates a record of security weaknesses, helps identify recurring problems, and allows organizations to improve their systems beyond fixing individual issues.

Topic 005 - Expert Evaluation

20. Why do some AI outputs need expert human evaluation instead of automated checks?

Automated checks are useful for verifying measurable requirements, but they cannot reliably evaluate every aspect of an AI-generated response.

Some outputs require specialized knowledge and human judgment.

Examples include:

- Medical or legal information.
- Security recommendations.
- Complex architectural decisions.
- Ethical and fairness considerations.
- Accuracy in specialized technical fields.

Experts can evaluate whether an answer is factually correct, appropriate, safe, and consistent with professional standards.

Key takeaway: Expert human evaluation is necessary when an AI output requires specialized knowledge, contextual understanding, or judgment that automated checks cannot reliably provide.

21. Why do evaluation rubrics make human judgments more consistent?

An evaluation rubric provides predefined criteria for judging the quality of an AI-generated response.

Instead of relying entirely on personal opinions, evaluators use the same standards when reviewing outputs.

A rubric might evaluate:

- Accuracy.
- Relevance.
- Completeness.
- Clarity.
- Safety.
- Consistency with requirements.

For example, reviewers could score each category using a scale from 1 to 5.

Rubrics help:

- Reduce subjective differences between reviewers.
- Establish clear evaluation standards.
- Make results easier to compare.
- Identify specific areas needing improvement.
- Support more repeatable evaluations.

Key takeaway: Evaluation rubrics make human reviews more structured and consistent by giving reviewers shared criteria for judging AI outputs.

22. What are the strengths and risks of using an LLM to judge another LLM's output?

Using one LLM to evaluate another LLM is sometimes called LLM-as-a-judge.

It can help automate the evaluation of large numbers of responses.

Strengths:

- Can evaluate responses quickly.
- Reduces the amount of manual review required.
- Can apply consistent evaluation criteria.
- Helps compare multiple responses.
- Can identify missing information or unclear explanations.

Risks:

- May produce incorrect evaluations.
- Can share similar biases with the model being evaluated.
- May favor responses that sound convincing rather than those that are factually correct.
- Can overlook subtle technical mistakes.
- May judge outputs inconsistently.

Human experts should periodically review the judge model's evaluations, especially for high-risk or specialized tasks.

Key takeaway: LLM-as-a-judge provides a scalable way to evaluate AI outputs, but it is not completely reliable. Human oversight is still important to verify evaluation quality and identify potential bias.