# Reviewing AI-Generated Code

AI-generated code needs the same review as code written by a colleague, and in some ways more care. This file covers why, what usually goes wrong and how we check for it.

## Why Review Matters

AI-generated code is fluent. It's well formatted, uses reasonable names and often comes with a confident explanation. That polish makes it easy to trust more than it deserves; the tendency to over-trust output from an automated tool is called **automation bias**. But as we saw in [How LLMs Work](001%20-%20How%20LLMs%20Work.md), the model generates plausible code, not verified code. Looking right and being right are separate questions.

Once we accept generated code, it's our code. The model won't maintain it, debug it in production or answer for it in a code review.

## Common Defects and Why They Occur

| Defect | Why it happens |
| :--- | :--- |
| Hallucinated APIs | The model generates names that fit the pattern, whether or not they exist. |
| Outdated libraries or patterns | Training data has a cutoff, and older code is more common in it than recent code. |
| Security flaws | Training data includes plenty of insecure code, and the model favors short, working examples. |
| Missing edge cases and error handling | Typical example code covers the main path; null, empty and failure cases are often skipped. |
| Subtle logic errors | Off-by-one errors, wrong conditions and swapped arguments look plausible and survive a quick read. |
| Ignoring our codebase | The model only knows the project through the context it was given, so it may duplicate helpers or break conventions. |

## Confirming APIs Exist

Since a hallucinated method can look exactly like a real one, we confirm rather than assume:

- **Let the tools check.** In Java and TypeScript, the compiler or type checker flags methods that don't exist. Code that compiles isn't necessarily correct, but code that doesn't compile is an immediate signal.
- **Check the official documentation** for any method or option we don't recognize, especially its parameters and what it returns or throws.
- **Verify packages before installing.** A suggested package name may not exist, or may belong to someone other than the library we expect. We confirm the package on its official registry and project page before adding it as a dependency.
- **Check versions.** If the code uses a library, we confirm the API matches the version our project uses.

## Security Flaws

Security problems deserve their own pass, because they rarely cause visible failures. A query built by string concatenation works fine in testing and still allows SQL injection.

```java
String sql = "SELECT * FROM users WHERE email = '" + email + "'";
ResultSet rs = statement.executeQuery(sql);
```

*Generated code that works but is open to SQL injection, since `email` is pasted directly into the query.*

```java
PreparedStatement ps = connection.prepareStatement("SELECT * FROM users WHERE email = ?");
ps.setString(1, email);
ResultSet rs = ps.executeQuery();
```

*The fix: a parameterized query keeps user input separate from the SQL.*

When reviewing, we look for:

- user input reaching queries, commands, file paths or HTML without validation or escaping
- secrets, keys or passwords written into the code
- missing authentication or authorization checks
- sensitive data written to logs or error messages

## What Tests Catch and Miss

Running tests is the most reliable way to verify that generated code behaves as intended. A test executes the code and checks the result, which is exactly the step the model skipped.

Tests have limits, though:

- **They only check what they cover.** An untested edge case can still be wrong.
- **They don't catch everything.** Security flaws, poor readability, inefficiency and mismatched conventions usually pass tests.
- **Generated tests can share the code's mistakes.** If the same misunderstanding produced both the code and its tests, the tests will pass. We write or at least check the expected values ourselves, from the requirements rather than from the generated code.

Tests and careful reading work together. Neither is enough alone.
