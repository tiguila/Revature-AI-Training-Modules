# Prompting for Code

## Setup

| Software | Required Version |
|---|---|
| JDK | 21 or later |
| Maven | 3.9.0 or later |
| VS Code | 1.116 or later |

Copilot is built into VS Code, so there's nothing extra to install. We click the **Accounts** icon at the bottom of the left-hand bar and choose **Sign in to use Copilot**, then sign in with a GitHub account. An account without a Copilot plan is enrolled in Copilot Free, which is all this lab needs.

We open this folder in VS Code and build the project from a terminal in the same folder:

```bash
mvn clean compile
```

*Compiles the project without running the tests.*

The build should end with:

```text
[INFO] BUILD SUCCESS
```

Next, we confirm Copilot is ready. We click the Copilot icon in the VS Code status bar and check that we're signed in and have chat requests remaining. This lab uses about three chat requests.

## Primer

This lab practices writing prompts that produce working code on the first or second try. We'll write a **zero-shot prompt**, an instruction with no examples, built from four parts: the **task**, the **context**, the **constraints** the result must meet and the **output format** we want back. When the result falls short, we'll practice **iterative prompting**: refining the prompt with what was missing rather than running it again. Then we'll write a **few-shot prompt**, which uses worked examples to show the model a format that would be tedious to describe in words.

The project has two methods to fill in, `Slugs.toSlug` and `OrderCodes.format`, each with a test class that's already written. The tests are provided and we don't change them; they tell us whether our prompt said enough.

Running all the tests now shows nine errors, because neither method has been written yet:

```bash
mvn test
```

*Runs every test in the project.*

```text
[ERROR] Tests run: 9, Failures: 0, Errors: 9, Skipped: 0
[INFO] BUILD FAILURE
```

## Exercise 1: Writing a Structured Prompt

A model fills any gap in a prompt with the most common assumption. The more of the task, context, constraints and output format we state, the less it has to guess. Here we'll write one prompt for `Slugs.toSlug`, which turns a page title into a URL slug, and let the tests show whether it was complete.

These are the method's requirements:

- the slug is lowercase
- words are joined by a single hyphen
- `&` becomes the word `and`
- any other character that isn't a letter or digit separates words
- the slug never starts or ends with a hyphen
- blank or `null` input returns an empty string

1. We'll open `src/main/java/com/example/prompting/Slugs.java` so Copilot has it as context, then open the Copilot Chat view and choose **Ask** mode.

2. We'll write the prompt in four parts. The task, context and output format are below; under `Constraints`, we'll add one line for each requirement in the list above.

   ```text
   Task: Write the Java method public static String toSlug(String title) in the class Slugs.
   Context: Java 21, no external libraries. The slug is used in page URLs.
   Constraints:
   - 
   Output format: Return only the method, with no explanation.
   ```

   *The prompt skeleton. Each requirement becomes one constraint line.*

3. We'll send the prompt once. When Copilot responds, we copy the method it returns into `Slugs.java`, replacing the existing `toSlug` method.

4. We'll run this exercise's tests:

   ```bash
   mvn test -Dtest=SlugsTest
   ```

   *Runs only the tests for `Slugs`.*

5. If a test fails, we read its name and the expected and actual values. For example, a prompt that leaves out the `&` rule can produce this:

   ```text
   [ERROR]   SlugsTest.replacesPunctuationWithASingleHyphen:16 expected: <java-and-sql-a-primer> but was: <java-sql-a-primer>
   ```

   We don't send the same prompt again; that would only produce another guess. Instead, we send one short follow-up in the same chat that states the missing constraint, such as "Also, replace & with the word and." Then we copy the new method into `Slugs.java` and run the tests again.

### Check

```text
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Wrap-up

We turned a list of requirements into a prompt with a task, context, constraints and an output format, and used the tests to see whether it was complete. When something was missing, we refined the prompt with exactly that detail instead of hoping a rerun would get it right.

## Exercise 2: Showing a Format with Examples

Some formats are easier to show than to describe. `OrderCodes.format` builds an order code from a customer's last name, an order number and a date, following a format specific to this project. Rather than describing every rule, we'll give the model a few examples and let it work out the pattern.

1. We'll open `src/main/java/com/example/prompting/OrderCodes.java`, and start a new chat in **Ask** mode, so the previous exercise's conversation doesn't carry over.

2. We'll write a prompt with a one-line task and three examples. The first example is filled in; we'll add the other two lines ourselves, in the same format, for these inputs and outputs:

   - `"okonkwo"`, order `310`, placed `2025-11-30` gives `"OKO-2025-0310"`
   - `"Ng"`, order `7`, placed `2026-01-09` gives `"NGX-2026-0007"`

   ```text
   Write the Java method public static String format(String lastName, int orderNumber, LocalDate placedOn)
   in the class OrderCodes. Java 21, no external libraries. It builds an order code, as in these examples:

   format("Garcia", 42, 2026-03-05) -> "GAR-2026-0042"

   Return only the method, with no explanation.
   ```

   *A few-shot prompt. The examples carry the format; the prompt never states the rules in words.*

   Each example shows something different: the second shows that names are uppercased, and the third shows what happens when a name has fewer than three letters. Good examples follow the same layout and include the less obvious cases.

3. We'll send the prompt once, copy the returned method into `OrderCodes.java` and run this exercise's tests:

   ```bash
   mvn test -Dtest=OrderCodesTest
   ```

   *Runs only the tests for `OrderCodes`. They use different inputs from our examples, so they check that the model learned the pattern, not just the examples.*

### Check

```text
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Wrap-up

Three short examples carried a format that would have taken several sentences to describe: the three-letter prefix, the uppercase, the `X` padding and the four-digit order number. The tests used new inputs, which confirmed the model followed the pattern instead of copying our examples.

## Summary

We wrote a zero-shot prompt with a task, context, constraints and output format, refined it once with a missing constraint instead of rerunning it, and wrote a few-shot prompt whose examples carried a project-specific format. Running the full test suite with `mvn test` should now show all nine tests passing.
