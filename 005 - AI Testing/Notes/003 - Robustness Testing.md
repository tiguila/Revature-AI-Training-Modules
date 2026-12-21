# Robustness Testing

An LLM app that works on clean, expected input may still fail on the messy input real users send. **Robustness testing** checks how an app behaves when input varies from what it was designed and tested for.

## What Robustness Testing Adds

Functional testing confirms the app produces the right output for expected inputs. Robustness testing asks what happens when inputs are slightly off, unusual or extreme, and whether the app still behaves sensibly.

This matters more for LLM apps than for traditional code. A traditional function given unexpected input usually fails visibly with an error. An LLM app almost always produces *something*, and that something can be confidently wrong. Small changes to input can also change output in ways that don't follow obvious rules, so passing functional tests says little about behavior on input that differs from the test cases.

## Input Perturbation

**Input perturbation** means making small changes to inputs that shouldn't change the correct answer, then checking whether the output stays consistent. Useful perturbations for LLM apps include:

- typos and misspellings
- different phrasing of the same request
- extra whitespace, odd capitalization or missing punctuation
- added irrelevant detail
- reordered information
- informal language or abbreviations

If "What's my order status?" works but "whats the status of my ordr" gets a confused answer, the app is fragile in a way users will run into.

## Out-of-Distribution Inputs

**Out-of-distribution (OOD)** inputs are unlike anything the app was designed or tested for: a question in another language, a topic outside the app's purpose, an unusually long document, an empty message.

Models often fail on these because their behavior on familiar inputs doesn't carry over reliably to unfamiliar ones, and they rarely signal that they're out of their depth. Instead of saying "I can't help with that," the model may produce a fluent, plausible and wrong answer. Robustness testing checks that the app handles OOD input safely: declining, asking for clarification or falling back gracefully.

## Stress Testing

**Stress testing** pushes the app to its limits: very long inputs, inputs near the context window size, many requests in a short time, long multi-turn conversations.

The difference from robustness testing is the kind of variation. Robustness testing varies the *content* of normal-sized inputs. Stress testing varies the *load and size*, looking for the point where behavior degrades: truncated context, timeouts, slower responses or answers that lose track of earlier information.

## Logging Failures

Since LLM output varies from run to run, a failure we saw once may not happen again when we try it. A failure log has to capture enough to reproduce and investigate the problem:

- the exact input, including any system prompt and conversation history
- the full output
- the model and settings used, where known
- the date, since models behind a tool can change
- what was expected and why the output was wrong
- whether it happened again on a retry

With nondeterministic systems, the log is often the only evidence a failure happened. Recording failures systematically also shows patterns, such as a particular kind of input that fails repeatedly, that individual reports would miss.
