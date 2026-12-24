004 - AI Agents — Review Questions

Use these questions while you read the notes. Each one points at something worth understanding well enough to talk about on the job.

Topic 001 - AI Agent Fundamentals

1. How does an AI agent differ from a chat assistant?

A chat assistant primarily responds to questions and provides information, while an AI agent can take actions to complete tasks.

Chat assistant:

- Answers questions and explains concepts.
- Generates code and suggests solutions.
- Primarily interacts through conversation.

AI agent:

- Plans and executes tasks.
- Uses tools to interact with files, systems, and applications.
- Can make changes and run commands.
- Observes results and adjusts its actions.

Key takeaway: A chat assistant mainly provides answers, while an AI agent can take actions and work toward completing a goal.

2. How does the agent loop of planning, acting and observing work?

An AI agent typically operates through a repeating cycle called the agent loop.

1. Planning: The agent analyzes the task and determines the steps needed to complete it.
2. Acting: The agent performs an action, such as editing a file or running a command.
3. Observing: The agent examines the result to determine whether the action worked.
4. Adjusting: The agent uses the observed results to decide what to do next.

For example, when fixing a bug, an agent might inspect the code, modify a function, run tests, analyze any failures, and make additional changes.

Key takeaway: The agent loop allows an AI agent to work through multiple steps, evaluate results, and adjust its approach until the task is completed.

3. Why do agents need tools, and what risks come with giving them access to files and the terminal?

Agents need tools because they cannot complete many real development tasks through conversation alone. Tools allow them to interact with their environment and perform actions.

Examples include:

- Reading and editing files.
- Running tests and terminal commands.
- Searching through a codebase.
- Installing dependencies.
- Interacting with external services.

However, tool access introduces risks:

- Files could be accidentally modified or deleted.
- Commands could damage the development environment.
- Dependencies could be installed incorrectly.
- Sensitive information could be exposed.
- Unintended changes could affect other parts of the project.

Developers should restrict permissions, review important actions, and avoid giving agents unnecessary access.

Key takeaway: Tools allow agents to perform real development tasks, but their access must be controlled to prevent unintended changes, security issues, and data loss.

4. What kinds of tasks do agents handle poorly, and why?

Agents can struggle with tasks that are ambiguous, poorly defined, or require significant human judgment.

Examples include:

- Tasks with unclear requirements or acceptance criteria.
- Complex architectural decisions involving business trade-offs.
- Changes involving sensitive data or security requirements.
- Problems requiring knowledge of undocumented systems.
- Tasks that depend on assumptions the agent cannot verify.

These difficulties occur because agents rely on available context and instructions. If important information is missing, they may make incorrect assumptions or produce unsuitable solutions.

Key takeaway: Agents work best with clearly defined, verifiable tasks. Ambiguous or high-risk decisions still require human judgment and oversight.

5. How should the level of autonomy given to an agent match the risk of the task?

An agent's autonomy should increase only when the potential consequences of its actions are understood and controlled.

For low-risk tasks, such as generating documentation or suggesting code, the agent can generally operate with more freedom.

For higher-risk tasks, such as modifying authentication, deleting files, or changing production systems, stronger human supervision is necessary.

A practical approach:

Task risk | Appropriate autonomy
Low | Allow the agent to perform routine tasks with basic review.
Medium | Require approval for significant changes and review the results.
High | Restrict permissions and require human approval before important actions.

Key takeaway: The higher the potential impact of a mistake, the more human supervision and approval an agent should require.

Topic 002 - Code Generation with Agents

6. Why does a clear, scoped task spec matter more for an agent than for a chat prompt?

A clear task specification is especially important for an agent because it can take actions and modify the project rather than simply provide suggestions.

A good specification should define:

- What needs to be implemented.
- Which files or components are involved.
- What behavior is expected.
- What limitations must be respected.
- How success should be verified.

Without clear instructions, an agent may modify unrelated files, misunderstand requirements, or implement unnecessary functionality.

Key takeaway: A clear, scoped specification keeps an agent focused, limits unnecessary changes, and makes the final result easier to review.

7. Why does breaking a large task into smaller ones improve agent results?

Breaking a large task into smaller tasks makes the work easier to understand, implement, and verify.

Benefits include:

- Reducing the complexity of each individual task.
- Making changes easier to review.
- Identifying errors earlier.
- Limiting unintended modifications.
- Allowing tests to run after each stage.
- Making it easier to reverse problematic changes.

For example, instead of asking an agent to build an entire authentication system, separate the work into user registration, login, authentication validation, and testing.

Key takeaway: Smaller tasks give agents clearer objectives and make development easier to control, test, and troubleshoot.

8. Why should agent changes be reviewed as a diff before they are accepted?

A diff shows exactly what an agent added, removed, or modified in the codebase.

Reviewing the diff helps developers:

- Identify unintended changes.
- Detect incorrect or unnecessary code.
- Check whether existing functionality was affected.
- Verify that changes follow project conventions.
- Identify potential security and maintainability problems.

Even when an agent reports that a task was completed successfully, its changes may still contain mistakes.

Key takeaway: Reviewing the diff allows developers to understand and verify every important change before accepting an agent's work.

9. How do we decide between refining an agent's output and starting over with a better spec?

The decision depends on how well the existing output matches the original requirements.

Refine the output when:

- The overall implementation is correct.
- Only small mistakes or missing details remain.
- The agent understood the main requirements.
- The existing changes provide a useful foundation.

Start over with a better specification when:

- The agent misunderstood the task.
- The implementation follows the wrong approach.
- Changes extend beyond the intended scope.
- Important requirements were overlooked.
- Repeated corrections are not improving the result.

Key takeaway: Refine output when the foundation is correct. Start over when the underlying approach or understanding of the task is wrong.

Topic 003 - Test Creation with Agents

10. Why can AI-generated tests pass while failing to catch real bugs?

AI-generated tests can pass because they may only verify that the code behaves as currently implemented rather than checking whether it behaves correctly according to the requirements.

For example, a test might confirm that a function returns a value without checking whether that value is mathematically correct.

Common problems include:

- Testing only normal inputs.
- Missing important edge cases.
- Repeating the implementation's incorrect assumptions.
- Using expected results that are themselves incorrect.
- Failing to test error conditions.

Key takeaway: Passing tests do not automatically prove that the code is correct. Tests must verify expected behavior, including situations where the code might fail.

11. How can we check whether a generated test would catch a real bug?

One useful technique is mutation testing, which involves deliberately introducing a small defect into the code and checking whether the tests detect it.

Other approaches include:

- Reviewing whether tests cover important requirements.
- Testing boundary values and invalid inputs.
- Checking expected results independently.
- Temporarily changing logic to see whether tests fail.
- Comparing test behavior against known bugs.

For example, if a function should reject negative numbers, temporarily remove that validation and verify that the relevant test fails.

Key takeaway: A good test should fail when the code contains a meaningful defect. Mutation testing and deliberate bug scenarios help evaluate whether tests actually protect against errors.

12. Why do agents tend to test the happy path, and how do we push them toward edge cases?

Agents often focus on the happy path because it represents the normal situation where inputs are valid and operations succeed. These scenarios are easier to identify and implement from basic requirements.

However, real applications must also handle unexpected situations.

To encourage broader test coverage, explicitly request:

- Empty and null inputs.
- Invalid data types and formats.
- Minimum and maximum values.
- Boundary conditions.
- Missing resources.
- Permission and authentication failures.
- Network errors and unexpected exceptions.

For example, when testing a registration function, ask the agent to test duplicate emails, invalid email formats, missing passwords, and password requirements.

Key takeaway: Agents need explicit instructions to test failure scenarios and edge cases, not just situations where everything works correctly.

13. Why is high coverage not proof of good tests?

Code coverage measures how much of the code is executed when tests run. However, it does not measure whether the tests correctly verify the application's behavior.

A test suite can achieve high coverage while still:

- Missing important assertions.
- Accepting incorrect results.
- Ignoring security vulnerabilities.
- Failing to test boundary conditions.
- Overlooking important business requirements.

For example, a test may execute every line of a function without checking whether the returned result is correct.

Key takeaway: High coverage shows that code is being executed, not that it is being tested effectively. Good tests must verify expected behavior and detect meaningful defects.

Topic 004 - GitHub Copilot Agent Mode

14. How does Agent Mode carry a task from planning through editing and verifying?

GitHub Copilot Agent Mode can handle a development task through multiple coordinated steps.

Its workflow generally includes:

1. Planning: Understands the request and identifies the necessary changes.
2. Investigating: Examines relevant files, code, and project structure.
3. Editing: Modifies the files required to complete the task.
4. Executing: Runs available commands, tests, or other tools.
5. Verifying: Reviews the results and identifies remaining problems.
6. Adjusting: Makes additional changes when necessary.

For example, when asked to fix a bug, Agent Mode can investigate the affected function, modify the implementation, run tests, and address failures.

Key takeaway: Agent Mode can manage an entire development workflow by planning, investigating, editing, and verifying changes rather than simply suggesting code.

15. Why does Agent Mode ask for approval before running terminal commands?

Terminal commands can have significant effects on a development environment, so approval helps prevent unintended or potentially harmful actions.

Commands might:

- Modify or delete files.
- Install or remove dependencies.
- Change project configuration.
- Access sensitive information.
- Execute scripts that affect the system.

Approval gives developers an opportunity to inspect what the agent intends to execute and decide whether it is safe.

Key takeaway: Command approval provides human oversight and helps prevent agents from executing unwanted or potentially dangerous operations.

16. How do checkpoints let you recover from an agent's unwanted changes?

Checkpoints provide recovery points that allow developers to return to an earlier state when an agent makes unwanted changes.

They help developers:

- Review progress between stages.
- Compare changes against earlier versions.
- Undo problematic modifications.
- Recover from an incorrect implementation.
- Experiment with changes more safely.

For example, if an agent modifies several files and introduces bugs, a developer can use an appropriate checkpoint to restore the previous state rather than manually undoing every change.

Key takeaway: Checkpoints provide a safety mechanism for recovering from unwanted agent modifications and make experimentation easier to manage.

17. How do custom instructions shape what Agent Mode does?

Custom instructions provide Agent Mode with ongoing guidance about how a project should be developed.

They can define:

- Coding standards and naming conventions.
- Project architecture and folder structure.
- Preferred frameworks and libraries.
- Testing and error-handling requirements.
- Security expectations.
- Rules about modifying existing functionality.

For example, instructions might tell Agent Mode to reuse existing components, avoid unnecessary dependencies, follow the project's naming conventions, and run relevant tests after making changes.

This helps the agent produce changes that are more consistent with the existing codebase.

Key takeaway: Custom instructions guide Agent Mode's decisions and actions, helping it follow project standards and produce more consistent, maintainable code.