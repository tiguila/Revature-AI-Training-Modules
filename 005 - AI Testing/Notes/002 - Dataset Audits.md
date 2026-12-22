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

Representation and label quality are worth checking per category, not just overall. A dataset can be 90% correctly labeled overall while most of its errors sit in one small category, and only a per-category count shows that.

## Try It: Audit a Small Dataset

This is a sample from the evaluation set for a support chatbot. Each row is a customer question, its topic, and the label: what the chatbot should do with it. The labeling rule is: **escalate any question about account security to a person, and answer everything else directly.**

| # | Topic | Question | Label |
| :--- | :--- | :--- | :--- |
| 1 | billing | Why was I charged twice this month? | answer |
| 2 | billing | How do I download last year's invoices? | answer |
| 3 | security | Someone changed my password without asking me. | answer |
| 4 | billing | Can I switch to annual billing? | answer |
| 5 | billing | Is there a discount for nonprofits? | answer |
| 6 | billing | Why is there tax on my invoice? | answer |
| 7 | security | I got a login alert from another country. | escalate |
| 8 | billing | How do I update my card? | answer |
| 9 | billing | Can I get receipts by email? | answer |
| 10 | billing | When does my next payment go out? | answer |

We'll audit it the way we would a real dataset, by hand or with a few lines of code:

1. Count the rows per topic. What share of the set is about security?
2. Check every label against the rule. How many are wrong overall, and how many of those are security questions?
3. Imagine a chatbot that never escalates anything. What score would this set give it?

Only 2 of the 10 questions are about security, and 1 of those 2 is mislabeled: row 3 describes a hijacked account but is labeled `answer`. Overall, the labels are 90% correct, yet half the security labels are wrong. A chatbot that never escalated anything would score 9 out of 10 on this set while failing the one case that matters most. Neither problem shows until we count by topic.

## Reporting the Audit

An audit is only useful if others can act on it. A good audit report states:

- what data was examined and how
- what was found, with numbers where possible, such as group proportions or label error rates
- how serious each issue is and what part of the app it affects
- what should be done about each issue

A report that only says "the data is biased" gives the team nothing to fix. One that says "only 8% of evaluation examples are non-English queries, though 30% of real traffic is non-English" does.
