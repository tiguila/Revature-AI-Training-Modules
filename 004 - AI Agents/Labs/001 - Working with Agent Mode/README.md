# Working with Agent Mode

## Setup

| Software | Required Version |
|---|---|
| JDK | 21 or later |
| Maven | 3.9.0 or later |
| VS Code | 1.116 or later |

Copilot is built into VS Code, so there's nothing extra to install. We click the **Accounts** icon at the bottom of the left-hand bar and choose **Sign in to use Copilot**, then sign in with a GitHub account. An account without a Copilot plan is enrolled in Copilot Free, which is all this lab needs.

We open this folder itself in VS Code, using **File > Open Folder**, so Agent Mode works inside this project and picks up its instructions file. Then we build the project from a terminal in the same folder:

```bash
mvn clean compile
```

*Compiles the project without running the tests.*

The build should end with:

```text
[INFO] BUILD SUCCESS
```

Next, we confirm Copilot is ready. We click the Copilot icon in the VS Code status bar and check that we're signed in and have chat requests remaining. This lab uses two Agent Mode tasks. Each task takes several steps of model work, so it uses more of the allowance than a single chat question.

## Primer

This lab practices handing real work to an agent and staying in control of it. In **Agent Mode**, Copilot runs the **agent loop**: it plans a step, acts with a tool, such as editing a file or running a terminal command, observes the result and repeats until the task is done. We'll write a **task spec** with a goal, a scope and a clear finish line, **approve the terminal command** the agent wants to run, and **review its changes as a diff** before keeping them. Then we'll have the agent **generate unit tests** that cover named **edge cases**, and break the code on purpose to **check that the tests catch real bugs**.

The project is a small library loans system in `src/main/java/com/example/library`. Its code is provided:

- `Loan` is one borrowed book: its title, due date, how many times it has been renewed and whether another member has put it on hold.
- `FeeCalculator.lateFeeCents` is empty; the agent fills it in during Exercise 1.
- `RenewalPolicy.canRenew` is written and working; the agent writes its tests in Exercise 2.

The project also has a provided instructions file, `.github/copilot-instructions.md`, which tells Copilot the project's conventions and how to run its tests. Agent Mode adds it to every task automatically. We don't change it.

Running all the tests now shows the four tests for `FeeCalculator` failing, because the method hasn't been written yet:

```bash
mvn test
```

*Runs every test in the project.*

```text
[ERROR] Tests run: 4, Failures: 0, Errors: 4, Skipped: 0
[INFO] BUILD FAILURE
```

## Exercise 1: Running a Scoped Agent Task

An agent turns a vague task into many steps built on the wrong assumption, so the spec matters more than it does for a chat prompt. A good spec states the goal, which files to change, any constraints and a "done when" line the agent can check its own work against. While the agent works, we stay in the loop at two points: before it runs a terminal command, and before we keep its changes.

`FeeCalculator.lateFeeCents` should work out the late fee for a returned book. A test class for it, `FeeCalculatorTest`, is already written.

1. We'll open the Copilot Chat view and choose **Agent** from the mode list.

2. We'll write the task spec. The goal, rules and scope are below; we'll add a final line ourselves starting with `Done when:`, naming the command that shows the task is finished: running `FeeCalculatorTest` with Maven.

   ```text
   Implement FeeCalculator.lateFeeCents in src/main/java/com/example/library/FeeCalculator.java.
   Rules: a loan returned on or before its due date has no fee. Otherwise the fee is 25 cents
   for each day late, up to a maximum of 1000 cents.
   Only change FeeCalculator.java. Don't change any test.
   ```

   *The task spec. Its "done when" line gives the agent, and us, a check for the finished task.*

3. We'll send the task once. The agent reads the relevant files and edits `FeeCalculator.java`; its steps appear in the chat as it goes.

4. When the agent wants to run a terminal command, it stops and shows the command in the chat with an **Allow** button. A command can do things a file edit can't, such as install packages or delete files, and those effects can't be undone by reverting a file. So before approving, we read the command. We expect something like:

   ```bash
   mvn test -Dtest=FeeCalculatorTest
   ```

   *The command from our "done when" line. It only compiles the project and runs tests.*

   If it matches, we click **Allow**. If the agent proposes anything else, such as installing something or deleting files, we click **Skip** instead. The agent may run the tests more than once while it fixes its own mistakes; we read each command before allowing it.

5. When the agent finishes, the chat lists the files it changed. We'll click each file in the list to open its diff, which shows every line added or removed. We check that:

   - only `FeeCalculator.java` changed, and no test file is in the list
   - the changes stay inside `lateFeeCents`, apart from any `import` it needs
   - the code follows the rules in our spec: no fee on or before the due date, 25 cents a day after it, at most 1000

   Reading the diff, rather than just the finished file, is what shows a change we didn't ask for, such as an edited test. If every check holds, we click **Keep**. If a test file was changed, we click **Undo** for that file.

6. We'll confirm the result ourselves rather than relying on the agent's summary:

   ```bash
   mvn test -Dtest=FeeCalculatorTest
   ```

   *Runs only the tests for `FeeCalculator`.*

### Check

```text
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Wrap-up

One task showed the whole agent loop: the agent edited a file, ran the tests and responded to what it saw. We approved its command only after reading it, and checked the diff for anything outside the scope before keeping the change. The "done when" line gave both the agent and us the same finish line.

## Exercise 2: Generating Tests That Catch Bugs

An agent writing tests for existing code tends to read the code and expect whatever it does, so the tests pass even if the code is wrong. It also tends to test the **happy path**, the normal case, while bugs more often sit at the edges. We counter both by stating the rules in the task and naming the edge cases we want covered. Then we check the result the direct way: break the code on purpose and see whether the tests notice.

`RenewalPolicy.canRenew` decides whether a member can renew a loan. These are its rules:

- a loan on hold can't be renewed
- a loan can be renewed at most twice, so a loan already renewed 2 times can't be renewed again
- a loan can be renewed on or before its due date, but not after it

1. We'll start a new chat in **Agent** mode, so the previous task's conversation doesn't carry over.

2. We'll write the task spec. Under `Include tests for these edge cases`, we'll add one line for each of these cases ourselves:

   - today is exactly the due date
   - today is one day after the due date
   - the loan has been renewed exactly 2 times
   - the loan has been renewed once
   - the loan is on hold

   ```text
   Write unit tests for RenewalPolicy.canRenew in a new file
   src/test/java/com/example/library/RenewalPolicyTest.java.
   Rules: a loan can be renewed only if it isn't on hold, has been renewed fewer than 2 times,
   and today is on or before its due date.
   Base every expected result on these rules, not on the current code.
   Include tests for these edge cases:
   - 
   Only create RenewalPolicyTest.java. Don't change RenewalPolicy.java.
   Done when: mvn test -Dtest=RenewalPolicyTest passes.
   ```

   *The task spec. The rules give the tests their expected values, and the listed edge cases make sure the boundaries are tested.*

3. We'll send the task once, and read and allow its test command just as in Exercise 1.

4. When the agent finishes, we'll open the diff for the changed files. Only the new `RenewalPolicyTest.java` should be listed. We read each test and check its expected result against the rules above. For example, a test where today is the due date should expect `true`. Then we click **Keep**.

5. Now we'll check whether the tests catch real bugs, without using Copilot. We'll open `src/main/java/com/example/library/RenewalPolicy.java` and make a deliberate one-line bug in the due date rule. We change the last line of `canRenew` from:

   ```java
   return !today.isAfter(loan.dueDate());
   ```

   to:

   ```java
   return today.isBefore(loan.dueDate());
   ```

   *A deliberate bug: the loan can now only be renewed before the due date, not on it.*

   Then we run the tests:

   ```bash
   mvn test -Dtest=RenewalPolicyTest
   ```

   *Runs only the tests for `RenewalPolicy`.*

   At least one test should fail. The test names and counts depend on what the agent wrote, but the failure looks something like this:

   ```text
   [ERROR]   RenewalPolicyTest.renewsOnTheDueDate:20 expected: <true> but was: <false>
   ```

   We'll then change the line back to `return !today.isAfter(loan.dueDate());`.

6. We'll make a second deliberate bug, this time in the renewal limit. In the same method, we change:

   ```java
   if (loan.renewals() >= MAX_RENEWALS) {
   ```

   to:

   ```java
   if (loan.renewals() > MAX_RENEWALS) {
   ```

   *A deliberate bug: a loan renewed 2 times can now be renewed a third time.*

   We run the tests again, and a test for a loan renewed exactly 2 times should fail:

   ```text
   [ERROR]   RenewalPolicyTest.refusesAtTheRenewalLimit:35 expected: <false> but was: <true>
   ```

   Then we change the line back to `if (loan.renewals() >= MAX_RENEWALS) {`.

   If either bug leaves every test passing, the tests don't check that rule. That's the gap generated tests often have, and the fix is a test for the missing case. We write it ourselves by copying a neighboring test and changing its inputs and expected value.

### Check

With both bugs undone, the tests pass again:

```bash
mvn test -Dtest=RenewalPolicyTest
```

*Runs only the tests for `RenewalPolicy`.*

The test count depends on how many tests the agent wrote, so the first line varies:

```text
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Wrap-up

Stating the rules and naming the edge cases in the task gave the agent the right expected values and pushed it beyond the happy path. Breaking the code on purpose showed whether the tests actually checked those edges: a passing test suite only means something if it fails when the code is wrong.

## Summary

We gave Agent Mode a scoped task spec with a "done when" line, read and approved the terminal commands it ran, and reviewed its changes as a diff before keeping them. Then we had it generate tests for named edge cases, and broke the code on purpose to confirm those tests catch real bugs. Running the full test suite with `mvn test` should now show every test passing.
