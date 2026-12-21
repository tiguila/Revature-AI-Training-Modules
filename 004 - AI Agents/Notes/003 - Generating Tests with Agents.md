# Generating Tests with Agents

Writing tests is one of the most common jobs given to agents. It's also one where the output can look complete while proving very little.

## Passing Tests That Catch Nothing

An agent writing tests for existing code usually reads that code to decide what the tests should expect. If the code has a bug, the agent tends to write tests that expect the buggy behavior, and they pass. Tests generated this way describe what the code *does*, not what it *should* do.

Other common problems:

- **Weak assertions.** A test that checks the result isn't null, or that no exception was thrown, passes for almost any implementation.
- **Over-mocking.** When every dependency is mocked, the test may only confirm the mocks were called, not that the logic is right.
- **Tests adjusted to pass.** When asked to make failing tests pass, an agent may change the test instead of the code.

The fix is to tie expectations to requirements rather than to the implementation. We tell the agent what the correct behavior is, and we check the expected values ourselves.

## Checking That a Test Catches Bugs

The direct way to check a test is to break the code on purpose and see whether the test fails. We introduce a small, deliberate bug, such as flipping a comparison or returning the wrong value, and run the tests. If they still pass, they weren't checking that behavior. Then we undo the change.

```java
// Original
if (order.getTotal() >= FREE_SHIPPING_THRESHOLD) { return 0; }

// Deliberately broken: > instead of >=
if (order.getTotal() > FREE_SHIPPING_THRESHOLD) { return 0; }
```

*A deliberate one-character bug. A good test suite should fail when the total equals the threshold exactly.*

This idea, done automatically and at scale, is called **mutation testing**. Done by hand on the most important logic, it's a quick way to find out whether generated tests have teeth.

## Edge Cases

Agents tend to test the **happy path**, the normal case where inputs are valid and everything works, because that's what most example tests in their training data cover. Bugs more often live at the edges: empty collections, null values, zero, negative numbers, boundary values, duplicates, failures from dependencies.

We push agents toward edge cases by naming them in the task: "Include tests for an empty cart, a total exactly at the free-shipping threshold, and a payment service that throws." Listing the cases also lets us confirm afterward that each one was covered.

## Coverage Versus Quality

**Code coverage** measures which lines or branches ran during the tests. It shows what wasn't tested, which is useful. It doesn't show whether what *was* tested was checked properly. A test can execute every line of a method and assert nothing meaningful, giving full coverage and no protection.

Agents asked to "increase coverage" can do exactly that. High coverage from generated tests is a starting point for review, not evidence the code is well tested. What matters is whether the tests would fail if the behavior broke.
