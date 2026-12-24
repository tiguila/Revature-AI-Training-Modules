# 002 - GitHub Copilot — Review Questions

## Topic 001 - Copilot Chat Modes

### 1. Why does Copilot need a signed-in GitHub account, and how does the account's plan determine what features are available?

GitHub Copilot requires a signed-in GitHub account to authenticate the user, verify their subscription, and determine which Copilot features and usage limits they can access.

The account's plan determines:

- Which Copilot models and features are available.
- Usage limits for chat and code completions.
- Access to advanced capabilities such as Agent mode.
- Whether additional usage requires a paid subscription.

Key takeaway: The GitHub account identifies the user, while the subscription plan determines their available Copilot capabilities and usage limits.

### 2. How do inline completions differ from chat, and when is each the better fit?

Inline completions:

- Suggest code directly inside the editor as you type.
- Predict the next line, statement, or block of code.
- Help reduce repetitive typing.
- Best for writing routine code and completing familiar patterns.

Copilot Chat:

- Provides a conversational interface for interacting with code.
- Answers questions and explains existing code.
- Helps debug errors, generate code, and suggest improvements.
- Best for understanding problems and discussing implementation approaches.

Key takeaway: Use inline completions when writing code and Chat when you need explanations, reasoning, or assistance with a broader task.

### 3. How do Copilot's Ask, Edit and Agent modes differ in what they are allowed to do?

Ask mode:

- Answers questions about code.
- Explains functions, classes, and programming concepts.
- Suggests solutions without directly modifying files.
- Best for learning, investigation, and understanding code.

Edit mode:

- Makes changes to selected files.
- Can modify existing code based on your instructions.
- Helps implement specific changes across relevant files.
- Best for controlled code modifications.

Agent mode:

- Can independently investigate a task.
- Determines which files need to be changed.
- Can edit multiple files and perform development tasks.
- Can use available tools, such as terminal commands, depending on permissions and configuration.
- Best for larger tasks that require multiple steps.

Key takeaway: Ask explains, Edit modifies specified code, and Agent can plan and execute a broader development task.

### 4. How do you choose a mode for a given task?

Choose the mode based on the level of assistance and control required.

Task | Recommended mode
Understand an unfamiliar function | Ask
Explain an error message | Ask
Discuss possible solutions | Ask
Modify a specific function | Edit
Refactor selected files | Edit
Implement a feature across multiple files | Agent
Investigate and fix a complex issue | Agent

Key takeaway: Start with Ask when you need understanding, use Edit for controlled changes, and use Agent when the task requires multiple coordinated steps.

### 5. Why should we check remaining Copilot usage before starting a larger task on the Free plan?

Copilot Free has usage limits that restrict how much assistance is available within a given period.

Checking remaining usage helps you:

- Avoid running out of available requests during an important task.
- Plan larger development activities.
- Prioritize requests that provide the most value.
- Avoid interruptions while working.
- Decide whether a different approach or paid plan is necessary.

Key takeaway: Understanding usage limits helps prevent interruptions and makes better use of the available Copilot allowance.

Topic 002 - Copilot Instructions

### 6. Why do custom instructions produce more consistent output than repeating conventions in every prompt?

Custom instructions provide Copilot with persistent guidance about how a project should be developed.

They can define:

- Coding standards.
- Naming conventions.
- Preferred frameworks and libraries.
- Project architecture.
- Testing requirements.
- Documentation expectations.

Without custom instructions, developers may need to repeat these requirements in individual prompts.

Key takeaway: Custom instructions establish consistent project-wide expectations, reducing repetitive prompting and improving the consistency of generated code.

### 7. What belongs in repository instructions, and what belongs in an individual prompt?

Repository instructions should contain information that applies repeatedly across the project.

Examples:

- Programming languages and frameworks.
- Project architecture and folder structure.
- Naming and formatting conventions.
- Testing and error-handling standards.
- Security requirements.
- Build and deployment conventions.

Individual prompts should contain instructions specific to the current task.

Examples:

- The feature being implemented.
- The bug that needs fixing.
- The files that should be modified.
- Specific expected behavior.
- Acceptance criteria.
- Additional constraints for the current change.

Key takeaway: Repository instructions explain how the project should be developed; individual prompts explain what needs to be done right now.

### 8. How do path-specific instructions differ from repository-wide instructions, and when are they useful?

Repository-wide instructions:

- Apply broadly across the repository.
- Establish common coding standards and development practices.
- Provide general guidance to Copilot regardless of which project area is being modified.

Path-specific instructions:

- Apply only to files matching specified paths or patterns.
- Provide specialized guidance for particular directories or file types.
- Allow different parts of a project to follow different conventions.

For example:

Instruction type | Example
Repository-wide | Use consistent naming conventions and write unit tests.
Backend-specific | Follow REST API design principles and validate incoming requests.
Frontend-specific | Use reusable components and follow accessibility standards.
Test-specific | Use the project's established testing framework and naming conventions.

Path-specific instructions are particularly useful in large repositories containing multiple technologies, teams, or architectural layers.

Key takeaway: Repository-wide instructions establish common rules, while path-specific instructions provide additional guidance for particular areas of the codebase.

### 9. How do prompt files differ from custom instructions?

Custom instructions:

- Provide ongoing guidance to Copilot.
- Define project conventions and development expectations.
- Are automatically considered when applicable.
- Help maintain consistency across different tasks.

Prompt files:

- Store reusable prompts for specific tasks.
- Can be invoked when a particular workflow is needed.
- Provide structured instructions for repeatable activities.
- Help standardize tasks such as code reviews, test generation, and documentation.

Example:

Feature | Custom instructions | Prompt files
Main purpose | Define how Copilot should work | Define what Copilot should do
Usage | Ongoing guidance | Invoked when needed
Content | Project standards and conventions | Task-specific instructions
Example | Follow our coding standards | Review this code for security issues

Key takeaway: Custom instructions establish ongoing rules; prompt files provide reusable workflows for specific tasks.

Topic 003 - Copilot Context Awareness

### 10. How does Copilot decide what context to include with a request?

Copilot uses available information to understand the current request and determine which context is relevant.

Depending on the environment and task, this can include:

- The current file and selected code.
- Open editor tabs.
- Referenced files and symbols.
- Relevant code from the repository.
- Previous conversation messages.
- Custom instructions.
- Terminal output and diagnostic information.
- Additional context explicitly provided by the developer.

The available context depends on the Copilot feature, IDE, and task.

Key takeaway: Copilot combines the user's prompt with relevant editor, repository, conversation, and instruction context to generate an answer.

### 11. Why do chat references to specific files or symbols produce better answers than relying on what's open in the editor?

Explicit references help Copilot identify exactly which code should be considered.

For example, asking:

"Explain the calculateTotal() function in OrderService.java and identify where it is called."

is more precise than asking:

"Explain this function."

Specific references:

- Reduce ambiguity.
- Direct Copilot toward the correct implementation.
- Help identify dependencies and relationships.
- Reduce the likelihood of analyzing unrelated code.
- Improve the accuracy and relevance of responses.

Key takeaway: Explicitly identifying files, functions, and symbols gives Copilot more precise context than relying only on the currently open editor.

### 12. How does the context window limit what Copilot can consider in a large codebase?

A context window is the amount of information a model can process in a single interaction.

It has a finite capacity, so Copilot cannot necessarily consider every file in a large repository simultaneously.

When the available context exceeds that capacity:

- Some information may be excluded.
- Less relevant information may be prioritized for omission.
- Large files may not be considered in their entirety.
- Important dependencies may be missed if they are not included.
- The response may lack details from parts of the codebase outside the available context.

Key takeaway: The context window limits how much code and supporting information Copilot can consider at one time. Relevant context should therefore be selected carefully.

### 13. Why can too much or irrelevant context make Copilot's answers worse?

More context does not automatically produce better answers.

Excessive or irrelevant information can:

- Distract Copilot from the actual problem.
- Introduce unrelated code and assumptions.
- Make important details harder to identify.
- Consume limited context-window capacity.
- Increase the possibility of overlooking relevant information.

For example, if you need to fix a problem in one API endpoint, including unrelated frontend components and database scripts may add unnecessary complexity.

A better approach is to provide:

- The relevant source files.
- The specific functions or classes involved.
- Related dependencies.
- Error messages or logs.
- Clear expected behavior.

Key takeaway: Good context is relevant context. Providing focused information helps Copilot understand the problem and produce more accurate answers.

Final Review - Key Concepts

Topic | Main concept to remember
Copilot Chat Modes | Ask explains, Edit modifies, Agent executes broader tasks.
Copilot Instructions | Persistent instructions improve consistency.
Repository vs. Prompt | Repository instructions define standards; prompts define individual tasks.
Path-specific Instructions | Apply specialized rules to selected parts of a repository.
Prompt Files | Store reusable instructions for specific workflows.
Context Awareness | Copilot uses relevant editor, repository, and conversation information.
Explicit References | File and symbol references improve precision.
Context Window | Limits how much information the model can consider.
Context Quality | Relevant, focused context produces better results.

Overall takeaway: GitHub Copilot is most effective when developers understand its modes, configure appropriate instructions, and provide clear, relevant context. It is an AI development assistant, not a replacement for developer judgment, code review, testing, or responsibility for the final implementation.