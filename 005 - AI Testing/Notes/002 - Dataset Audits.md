# Dataset Audits

LLM apps depend on data at several points: the examples placed in prompts, documents the app retrieves to answer questions, and the test sets used to evaluate it. A **dataset audit** examines that data for problems before they show up as unfair or unreliable behavior.

## Representation and Imbalance

A dataset is **imbalanced** when some groups or cases appear far more often than others. Imbalance causes problems in two directions.

If the data an app relies on underrepresents a group, the app handles that group's inputs less well, because it has fewer relevant examples to draw on. If an evaluation set is imbalanced, the test results mislead: an app can score well overall while failing badly on a group that makes up only a small part of the test data. A 95% success rate means little if the 5% of failures all come from one group.

The same applies to kinds of input, not just groups of people. A support chatbot evaluated mostly on billing questions tells us little about how it handles account security questions.

## Label Quality

Many datasets come with **labels**: the correct answer, category or rating for each example. Labels define what "right" means, so wrong labels teach the wrong lesson. Few-shot examples with wrong labels push the model toward wrong answers, and an evaluation set with wrong labels marks good outputs as failures and bad outputs as passes.

That's why label quality matters as much as the amount of data. Adding more examples doesn't fix systematic labeling errors; it reinforces them. Labels written by people also carry those people's biases, which then pass into whatever uses the data.

## What an Audit Checks

A dataset audit typically checks:

- **Representation.** Which groups, input types and scenarios are present, and in what proportions.
- **Label quality.** Whether a sample of labels is correct and consistent.
- **Gaps.** Cases the app will meet in use that the data doesn't cover.
- **Provenance.** Where the data came from and how it was collected.

**Provenance** matters because the source shapes everything about the data. Data scraped from one website reflects that site's users. Data labeled by a single person reflects that person's judgment. Data collected years ago may not reflect current users. Knowing the origin tells us which biases and gaps to look for, and whether we have the right to use the data at all.

## Reporting the Audit

An audit is only useful if others can act on it. A good audit report states:

- what data was examined and how
- what was found, with numbers where possible, such as group proportions or label error rates
- how serious each issue is and what part of the app it affects
- what should be done about each issue

A report that only says "the data is biased" gives the team nothing to fix. One that says "only 8% of evaluation examples are non-English queries, though 30% of real traffic is non-English" does.
