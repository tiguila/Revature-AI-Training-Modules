# Generating Code with Agents

Getting good code from an agent depends less on clever prompting and more on giving it a clear, bounded task and checking what it produces.

## Writing a Task Spec

A **task spec** is the description of what the agent should do. With chat, a vague prompt costs one weak answer that we read and refine. With an agent, a vague task leads to many steps built on the wrong assumption: files edited, commands run and changes stacked on changes, all of which we then have to review and undo.

A good spec states:

- **The goal.** What should be true when the task is done.
- **The scope.** Which files or areas to change, and which to leave alone.
- **Constraints.** Conventions to follow, dependencies not to add, signatures not to change.
- **How to verify.** Which tests should pass, or what command confirms success.

```text
Add a GET /api/orders/{id} endpoint to OrderController that returns the order as JSON,
using the existing OrderService.findById.
Return 404 if the order doesn't exist, using our NotFoundException.
Only change OrderController and its test class. Don't add dependencies.
Done when: OrderControllerTest passes, including a new test for the 404 case.
```

*A scoped task spec with a goal, boundaries, constraints and a clear finish line.*

The "done when" line matters most. It gives the agent something to check its work against in the loop, and gives us a quick way to confirm the result.

## Breaking Tasks Down

Large tasks go better as a series of smaller ones. Each small task needs less context, has fewer places to go wrong and produces a change small enough to review properly. If one step goes wrong, we lose only that step.

Instead of "build the order history feature," we hand off "add the repository query," then "add the service method with tests," then "add the endpoint." Planning the breakdown is also where Plan mode helps: we can have the agent propose the steps, adjust them, then run them one at a time.

## Reviewing Agent Changes as a Diff

We review an agent's work as a **diff**, the set of line-by-line changes, before accepting it. A diff shows everything the agent changed, including edits we didn't ask for: a file outside the scope, a test modified so it passes, a dependency added or a working method rewritten. Reading only the final version of one file would miss those.

Everything from [Reviewing AI-Generated Code](../../001%20-%20GenAI%20and%20AI-Assisted%20Coding/Notes/004%20-%20Reviewing%20AI-Generated%20Code.md) applies, with extra attention to scope. An agent that made tests pass by weakening them hasn't done the task.

## Refine or Start Over

When an agent's result isn't right, we have two options: refine with a follow-up, or discard the changes and start again with a better spec.

- **Refine** when the result is mostly right and the problem is small and specific: a missed case, a naming fix, a forgotten constraint.
- **Start over** when the agent misunderstood the task, went far outside its scope or has been patching its own fixes for several rounds. Each follow-up builds on everything before it, including the misunderstanding, so a clean start with a clearer spec usually costs less than continuing.
