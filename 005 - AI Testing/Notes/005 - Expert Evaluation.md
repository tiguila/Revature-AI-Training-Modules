# Expert Evaluation

Many LLM outputs can't be checked automatically. There's no single correct summary, explanation or answer to compare against. **Expert evaluation** uses people with the right knowledge to judge output quality instead.

## When Automated Checks Aren't Enough

Automated checks work when correctness is clear-cut: the output parses as JSON, contains the right value or passes a test. They fall short when quality depends on judgment: whether a medical explanation is accurate and safe, whether legal text is correct, whether advice fits the situation. Judging those needs **domain experts**, people who know the subject well enough to spot answers that are fluent but subtly wrong.

## Evaluation Rubrics

Without guidance, different evaluators judge the same output differently, and the same evaluator may judge inconsistently from day to day. An **evaluation rubric** fixes this by defining the criteria and what each score means: for example, accuracy, completeness and safety, each scored 1–3 with a description of what earns each score.

A rubric makes judgments consistent and comparable, so results from different evaluators can be combined and tracked over time.

## Using an LLM as a Judge

**LLM-as-judge** means using a model, given a rubric, to score another model's outputs. It's fast, cheap compared with expert time and consistent at scale.

It has real risks, though. A judge model can share the blind spots of the model being judged, favor longer or more confident answers, miss domain errors an expert would catch and score inconsistently from run to run. It works best as a first pass to sort large volumes of output, with experts checking a sample of its judgments and handling the cases that matter most.
