# Working with Copilot

## Setup

| Software | Required Version |
|---|---|
| JDK | 21 or later |
| Maven | 3.9.0 or later |
| VS Code | 1.116 or later |

Copilot is built into VS Code, so there's nothing extra to install. We click the **Accounts** icon at the bottom of the left-hand bar and choose **Sign in to use Copilot**, then sign in with a GitHub account. An account without a Copilot plan is enrolled in Copilot Free, which is all this lab needs.

We open this folder itself in VS Code, using **File > Open Folder**, rather than a parent folder. Copilot looks for the instructions file we write in Exercise 2 at the root of the open folder. Then we build the project from a terminal in the same folder:

```bash
mvn clean compile
```

*Compiles the project without running the tests.*

The build should end with:

```text
[INFO] BUILD SUCCESS
```

Next, we confirm Copilot is ready. We click the Copilot icon in the VS Code status bar and check that we're signed in and have chat requests remaining. This lab uses one chat request; Exercise 1 uses only inline completions, which don't draw on the chat allowance.

## Primer

This lab practices two ways of working with Copilot in a real project. We'll use **inline completions**, the suggestions that appear as we type, to finish a simple method. Then we'll write **repository custom instructions**, a file Copilot adds to every chat request, to **encode a project convention** once instead of repeating it in every prompt.

The project is a small coffee shop order system in `src/main/java/com/example/shop`. Some of its code is provided and we don't change it:

- `OrderLine` is one line of an order: an item, a quantity and a unit price in cents.
- `ValidationException` is the exception this project throws for any invalid input.

Our work goes in two empty methods, `Order.totalCents` and `Coupons.percentOff`. Each has a test class that's already written, and we don't change the tests.

Running all the tests now shows every test failing, because neither method has been written yet:

```bash
mvn test
```

*Runs every test in the project.*

```text
[ERROR] Tests run: 6, Failures: 3, Errors: 3, Skipped: 0
[INFO] BUILD FAILURE
```

## Exercise 1: Finishing a Method with Inline Completions

Inline completions appear as faded text ahead of the cursor. They fit when we already know what we're writing and just want to type less. `Order.totalCents` should add up each line's quantity times its unit price.

1. We'll open `src/main/java/com/example/shop/Order.java`, delete the `throw` line inside `totalCents`, and type the first line of the method:

   ```java
   int total = 0;
   ```

   *A running total. It gives Copilot a strong hint about what comes next.*

2. After we press Enter, Copilot suggests the next lines as faded text. We press **Tab** to accept a suggestion that loops over `lines` adding `line.quantity() * line.unitPriceCents()`, then `return total;`. If a suggestion isn't what we mean, we press **Esc** and type a little more ourselves.

3. We'll run this exercise's tests:

   ```bash
   mvn test -Dtest=OrderTest
   ```

   *Runs only the tests for `Order`.*

### Check

```text
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Wrap-up

We typed one line and let completions fill in the rest, using no chat requests.

## Exercise 2: Encoding a Convention in Repository Instructions

Some rules apply to every request in a project, such as which exception to throw for bad input. We could type a rule like that into each prompt, but sooner or later we'd forget it. **Repository custom instructions** live in `.github/copilot-instructions.md`, and Copilot adds them to every chat request in the project automatically.

This project's convention is that all invalid input throws `ValidationException`. Left to itself, Copilot usually throws `IllegalArgumentException`, which is the common Java choice. The tests for `Coupons.percentOff` expect `ValidationException`, so they'll show whether the instructions were applied.

1. We'll create a folder named `.github` at the root of the project, next to `pom.xml`, and a file inside it named `copilot-instructions.md`.

2. We'll start the file with a heading and the project's basics:

   ```markdown
   # Project conventions

   - Java 21, no external libraries.
   ```

   *The start of the instructions file. Each convention is one short bullet.*

   Then we'll add one more bullet ourselves stating the convention: invalid input throws `com.example.shop.ValidationException`, never `IllegalArgumentException`, and methods never return `null` or a default value for invalid input. We save the file.

3. We'll open `src/main/java/com/example/shop/Coupons.java`, open the Copilot Chat view, choose **Ask** mode and send this prompt once:

   ```text
   Write the Java method public static int percentOff(String code) in the class Coupons.
   A valid code is SAVE followed by a whole-number percentage from 1 to 50, such as SAVE15; return the percentage.
   Reject any other code, including null.
   Return only the method, with no explanation.
   ```

   *The prompt. It says which codes to reject, but not how; that comes from the instructions.*

   In everyday work, when a request depends on code that isn't open, we attach that file by typing `#` in the chat input and picking it, so Copilot works from the real code instead of guessing. Here we deliberately leave `ValidationException.java` unattached, so the instructions file alone has to carry the convention.

   Copilot's response lists the references it used. We expand that list and check that it includes `copilot-instructions.md`. If it doesn't, we check that the file is at `.github/copilot-instructions.md` in the folder open in VS Code, and that the **Use Instruction Files** setting (`github.copilot.chat.codeGeneration.useInstructionFiles`) is turned on.

4. We'll copy the method into `Coupons.java`, replacing the existing `percentOff` method, and run this exercise's tests:

   ```bash
   mvn test -Dtest=CouponsTest
   ```

   *Runs only the tests for `Coupons`.*

   If the generated code throws a different exception, the tests name it:

   ```text
   [ERROR]   CouponsTest.rejectsAnUnknownPrefix:18 Unexpected exception type thrown, expected: <com.example.shop.ValidationException> but was: <java.lang.IllegalArgumentException>
   ```

   That means the instructions weren't applied, or the bullet didn't state the convention clearly. We fix the file and send the request once more in a new chat.

### Check

```text
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Wrap-up

Our prompt never mentioned exceptions, yet the generated code threw `ValidationException`, because the convention came from the instructions file. Every later request in this project, from us or a teammate, gets the same rule without anyone having to remember it.
## Summary

We used inline completions to finish a method without spending chat requests, and encoded a project convention in repository custom instructions so it applied without being in the prompt. Running the full test suite with `mvn test` should now show all six tests passing.
