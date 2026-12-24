003 - AI Enhanced Workflow — Review Questions

Use these questions while you read the notes. Each one points at something worth understanding well enough to talk about on the job.

Topic 001 - Role Assignment

1. How does assigning a role change a model's output?

Assigning a role gives the model a specific perspective, responsibility, or area of expertise to use when responding.

For example, asking the model to act as a senior software engineer encourages it to focus on code quality, architecture, maintainability, and development best practices.

Assigning a role can influence:

- The terminology and language used in the response.
- Which aspects of a problem receive the most attention.
- The type of recommendations and solutions provided.
- The level of detail and technical depth.
- The criteria used to evaluate a particular situation.

For example:

- A security engineer focuses on vulnerabilities and security risks.
- A code reviewer focuses on readability, correctness, and maintainability.
- A performance engineer focuses on efficiency and resource usage.
- A software architect focuses on system design and architectural decisions.

Key takeaway: Assigning a role guides the model toward a particular perspective and helps produce responses that are more relevant to the task.

2. How does a system prompt differ from a role given in an ordinary prompt?

A system prompt establishes higher-level instructions that guide the model's behavior throughout an interaction. It can define the model's responsibilities, limitations, priorities, and general behavior.

A role given in an ordinary prompt is an instruction included in the user's message that asks the model to adopt a particular perspective for a specific task.

System prompt:

- Establishes overall behavioral instructions.
- Defines general responsibilities and boundaries.
- Usually applies across multiple requests within the interaction.
- Has higher instruction priority than ordinary user prompts.

Ordinary prompt role:

- Assigns a specific perspective or expertise.
- Can be changed between individual requests.
- Usually focuses on the current task.
- Helps direct the model's attention toward particular requirements.

For example:

System prompt: "You are a software development assistant. Prioritize correctness, security, and maintainability."

Ordinary prompt: "Act as a senior security engineer and review this authentication function for vulnerabilities."

Key takeaway: A system prompt establishes the model's overall behavior and instructions, while a role in an ordinary prompt provides task-specific guidance about the perspective the model should adopt.

3. Why can a narrow persona cause a model to overlook problems outside that role?

A narrow persona directs the model's attention toward a specific responsibility or area of expertise. While this can improve the depth of analysis in that area, it can also cause the model to overlook issues that fall outside the assigned perspective.

For example, asking a model to act only as a performance engineer may cause it to focus on execution speed and resource consumption while overlooking:

- Security vulnerabilities.
- Poor code readability.
- Maintainability problems.
- Incorrect business logic.
- Accessibility issues.

This happens because the role influences which aspects of the problem the model prioritizes when generating its response.

To reduce this limitation, developers can:

- Use broader roles when reviewing complex problems.
- Explicitly request multiple evaluation criteria.
- Ask the model to identify issues outside its primary area of expertise.
- Perform separate reviews using different perspectives.

Key takeaway: A narrow persona can create blind spots by focusing the model too heavily on one area. Important code reviews should consider multiple dimensions rather than relying on a single perspective.

4. Why might you review the same code with more than one role?

Reviewing the same code with multiple roles helps identify different types of problems that a single perspective might overlook.

Each role evaluates the code using different priorities and criteria.

For example:

Role | Main focus
Security engineer | Vulnerabilities, authentication, authorization, and data protection.
Performance engineer | Execution speed, memory usage, and efficiency.
Code reviewer | Readability, maintainability, and coding standards.
Software architect | Architecture, dependencies, and design decisions.
QA engineer | Functionality, edge cases, and test coverage.

Using multiple roles can:

- Provide a more comprehensive review.
- Identify problems across different areas.
- Reveal trade-offs between performance, security, and maintainability.
- Reduce the limitations of relying on one perspective.
- Help developers make better-informed decisions.

However, different roles may produce conflicting recommendations. Developers must evaluate those recommendations based on the project's actual requirements.

Key takeaway: Multiple roles provide different perspectives on the same code, helping identify a wider range of problems and produce a more complete review.

Topic 002 - Prompting Model Considerations

5. How do reasoning models and fast models differ, and when does each fit?

Reasoning models are designed to handle tasks that require more complex analysis, multiple steps, and deeper problem-solving. They generally spend more computational effort working through a problem before producing an answer.

Fast models prioritize speed and efficiency, making them suitable for straightforward tasks that do not require extensive reasoning.

Reasoning models:

- Better suited for complex problem-solving.
- Useful for debugging difficult issues.
- Helpful when analyzing system architecture.
- Suitable for tasks involving multiple requirements and constraints.
- Can require more processing time and computational resources.

Fast models:

- Produce responses more quickly.
- Suitable for simple questions and explanations.
- Useful for generating routine code.
- Helpful for formatting, summarizing, and rewriting content.
- Often more efficient for repetitive tasks.

Examples:

Task | Recommended model
Explain a simple function | Fast model
Generate a basic unit test | Fast model
Format or rewrite code | Fast model
Debug a complex issue | Reasoning model
Evaluate architectural trade-offs | Reasoning model
Analyze a complicated security problem | Reasoning model

Key takeaway: Use fast models for straightforward tasks where speed matters and reasoning models for complex tasks where deeper analysis is more valuable.

6. How does a model's context window size affect which tasks it suits?

A context window is the maximum amount of information, measured in tokens, that a model can process during an interaction.

The context window determines how much information the model can consider, including:

- User instructions and prompts.
- Source code and project files.
- Previous conversation messages.
- Documentation and technical references.
- Additional information provided during the task.

Models with smaller context windows are generally better suited to focused tasks involving limited amounts of information.

Models with larger context windows are more suitable for tasks involving extensive information, such as reviewing large files, analyzing multiple related components, or understanding a larger portion of a codebase.

For example:

Context requirement | Suitable task
Small | Explain a single function or fix a simple syntax error.
Medium | Review a class and its related dependencies.
Large | Analyze multiple files or investigate a complex feature across a repository.

However, a larger context window does not automatically guarantee better results. The information provided still needs to be relevant and organized.

Key takeaway: The context window determines how much information a model can consider at once. Larger context windows are useful for complex tasks involving more information, while smaller windows can be sufficient for focused tasks.

7. What does automatic model selection trade away compared with choosing a model yourself?

Automatic model selection allows the system to choose a model based on the task, availability, and other selection criteria rather than requiring the developer to choose one manually.

This provides convenience because developers do not need to evaluate and select a model for every request.

However, automatic selection trades away some control and predictability.

Automatic model selection:

- Simplifies the model selection process.
- Can select a model appropriate for the task.
- Reduces the need to understand differences between available models.
- May change which model handles similar requests.
- Provides less direct control over reasoning capability, speed, and resource usage.

Manual model selection:

- Gives developers control over which model is used.
- Allows deliberate selection based on task complexity.
- Makes it easier to prioritize speed or reasoning capability.
- Can provide more predictable behavior when using a specific model.
- Requires the developer to understand the available models and their limitations.

For example, a developer might manually choose a reasoning model when investigating a complex architectural problem but select a fast model when generating routine documentation.

Key takeaway: Automatic selection provides convenience but reduces control over model choice. Manual selection provides greater control and allows developers to match the model more deliberately to the task.

8. Why should usage limits shape how you prompt?

AI models and development tools often have usage limits that restrict the number of requests, available tokens, or amount of computational resources that can be used within a given period.

Understanding these limits helps developers use AI tools efficiently without unnecessarily consuming their available allowance.

Usage limits should influence prompting because:

- Long prompts consume more input tokens.
- Lengthy responses consume more output tokens.
- Repeated requests can use up available allowances.
- Complex reasoning tasks may consume more resources.
- Some models have stricter usage limits than others.

Developers can use their available usage more efficiently by:

- Providing clear and specific instructions.
- Including only relevant context.
- Avoiding unnecessary repetition.
- Requesting focused responses instead of excessive explanations.
- Choosing fast models for straightforward tasks.
- Reserving reasoning models for tasks that genuinely require deeper analysis.
- Refining an existing prompt instead of repeatedly starting from scratch.

For example, asking Copilot to review one specific function for a particular issue is generally more focused than asking it to review an entire repository without defining what to look for.

Key takeaway: Usage limits should encourage developers to write focused prompts, provide relevant context, and select appropriate models. The goal is to get useful results while avoiding unnecessary consumption of available resources.