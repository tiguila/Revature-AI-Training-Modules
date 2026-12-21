# Refactoring AI-Generated Code

Generated code that works is a starting point, not a finished product. **Refactoring** means changing the structure of code without changing what it does, and AI-generated code often needs it before it's ready to merge.

## Tests First

Since refactoring must not change behavior, we need a way to confirm the behavior stayed the same. That's what tests provide. If the generated code arrived without tests, we write a few that capture its current, correct behavior before touching it. Then after each change, a passing test run tells us we haven't broken anything.

Without tests, every refactor is a guess. With them, it's a safe, checkable change.

## Small Steps

We refactor in small steps, running the tests after each one: rename a variable, extract a method, remove a duplicate. If a test fails, we know exactly which change caused it.

The same applies when we ask an AI tool to do the refactoring. "Extract the validation logic into its own method" produces a change we can review in a minute. "Clean up this class" produces a large rewrite that is hard to review and may change behavior along the way. Small, specific requests are also cheaper in tokens.

## Matching Codebase Conventions

AI-generated code often drifts from how the rest of the project is written. The model knows general patterns from its training, but it only knows *our* project through the context we gave it. Without that context, it falls back on the most common style: different naming, a different error-handling approach, a different logging library or a hand-written helper where the project already has one.

When refactoring, we bring the code in line with the project: its naming, its existing utilities and its patterns for errors, logging and data access. Giving the model better context up front reduces this drift; the GitHub Copilot unit covers how to set project conventions once so every request follows them.

## Readability

Code that works isn't necessarily ready to merge. Teammates have to read and maintain it, so we check generated code for:

- long methods doing several jobs, which should be split
- vague names like `data`, `temp` or `result2`
- comments that restate the code instead of explaining why
- unnecessary complexity, such as extra layers or defensive checks that can never fail

## Removing Duplication

Generated code often contains **duplication**. Each request is answered on its own, so the model may repeat the same logic in several places, or rewrite logic that already exists elsewhere in the project because that code wasn't in its context.

Duplication matters because each copy has to be maintained separately. A bug fixed in one copy stays in the others.

```typescript
function createUser(email: string) {
  if (!email || !email.includes("@")) throw new Error("Invalid email");
  // ...
}

function updateEmail(userId: number, email: string) {
  if (!email || !email.includes("@")) throw new Error("Invalid email");
  // ...
}
```

*Generated code with the same validation repeated in two functions.*

```typescript
function requireValidEmail(email: string): void {
  if (!email || !email.includes("@")) throw new Error("Invalid email");
}

function createUser(email: string) {
  requireValidEmail(email);
  // ...
}

function updateEmail(userId: number, email: string) {
  requireValidEmail(email);
  // ...
}
```

*After refactoring: the validation lives in one function, so a future fix happens in one place.*
