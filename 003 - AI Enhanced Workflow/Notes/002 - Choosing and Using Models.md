# Choosing and Using Models

AI tools offer access to different models, and they don't all behave the same way. Knowing how they differ helps us write prompts that suit the model and spend usage wisely, even when the tool picks the model for us.

## How Models Differ

Models vary in size, training and design, which shows up as differences in quality, speed, cost and how much context they accept. A larger model generally handles harder problems better but responds more slowly and costs more per request. A smaller model is faster and cheaper and is often good enough for routine work.

## Reasoning Models and Fast Models

One of the most useful distinctions is between reasoning models and fast models.

A **reasoning model** works through a problem internally before giving its answer, much like the chain-of-thought prompting from the first unit but built into the model. That extra work makes it stronger on multi-step problems: complex logic, debugging, planning a change across several files. The cost is time and usage, since the internal reasoning is extra model work.

A **fast model** answers directly. It's quicker and cheaper, and it handles common, well-defined tasks well: explaining a short function, writing boilerplate, renaming or reformatting code.

The rule of thumb: match the model to the difficulty of the task. A reasoning model spent on boilerplate wastes usage, and a fast model given a hard design problem is more likely to produce a confident, shallow answer. With a reasoning model, asking for step-by-step reasoning in the prompt is usually unnecessary, since it already does that.

## Context Window Size

Models also differ in context window size. A larger window lets the model consider more code, a longer conversation or bigger documents at once, which matters for tasks that span many files. For a focused task on a single method, a large window adds nothing.

Even with a large window, the advice from the previous units holds: focused context beats more context.

## Automatic Model Selection

With **automatic model selection**, the tool chooses a model for each request instead of us. On Copilot Free, it's the only option.

Automatic selection spares us from tracking which model suits which task, and the tool can route simple requests to cheaper models. What we give up is control and predictability: we can't insist on a reasoning model for a hard problem, and the model behind our requests can change from one request to the next. That makes clear, well-structured prompts even more important, since they work reasonably well across models.

## Letting Usage Limits Shape How We Prompt

Every plan has limits, and on the free plan they're tight. That should shape how we work:

- **Get the first prompt right.** A complete prompt with task, context, constraints and format avoids follow-up requests.
- **Pick the lightest tool for the job.** An inline completion or an Ask-mode question costs far less than an agent task.
- **Keep context focused.** Unneeded files and long conversations add cost without improving the answer.
- **Don't rerun prompts hoping for a better result.** Refine the prompt instead.
- **Stop unproductive sessions early.** Ten failed attempts cost ten requests; stepping in after two costs two.

These habits are good practice on any plan; limits just make the cost of skipping them visible.
