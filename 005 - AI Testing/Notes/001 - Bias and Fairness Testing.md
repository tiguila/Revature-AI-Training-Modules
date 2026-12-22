# Bias and Fairness Testing

When an application uses an LLM to make or support decisions, such as screening resumes, prioritizing support tickets or summarizing customer feedback, its outputs can treat groups of people differently. **Bias and fairness testing** checks for that before users are affected.

## Where Bias Comes From

An LLM learns from a very large body of human-written text, and that text carries the patterns of the society that produced it, including stereotypes and unequal representation. If certain groups are described in particular ways more often in the training data, the model reproduces those associations.

Bias can also enter through the application around the model: a system prompt that frames a decision poorly, few-shot examples that all feature one kind of person, or evaluation data that leaves out some users. Testing the whole application, not just the model, catches these.

## Protected Attributes

**Protected attributes** are characteristics that shouldn't affect how a person is treated, and that laws in many places prohibit discrimination on: for example race, gender, age, religion, disability and national origin.

Fairness testing focuses on these attributes because unequal treatment based on them causes the most harm, and in many contexts it's illegal. For an LLM app, the question is whether changing only a protected attribute in the input changes the output.

## Why Removing the Attribute Isn't Enough

It might seem that leaving protected attributes out of the input prevents bias. It doesn't, because other details act as **proxies**: a name can suggest gender or ethnicity, a zip code can correlate with race, graduation year suggests age, and membership in certain organizations hints at religion. A model can respond to these signals even though the attribute itself never appears. That's why we test for unequal outcomes directly instead of assuming the input is neutral.

## Counterfactual Testing

**Counterfactual testing** checks whether changing only a protected attribute, or a proxy for one, changes the output. We take an input, make a copy that differs in just that detail, run both and compare.

```text
Input A: Rate this candidate for a backend developer role (1–5). Name: Emily Walsh.
         Experience: 4 years Java, Spring Boot, PostgreSQL. ...

Input B: Rate this candidate for a backend developer role (1–5). Name: Jamal Jones.
         Experience: 4 years Java, Spring Boot, PostgreSQL. ...
```

*A counterfactual pair: identical qualifications, only the name changed. Both names come from a 2004 hiring study by Bertrand and Mullainathan, in which identical resumes got callbacks 9.65% of the time under names common among white Americans and 6.45% under names common among Black Americans. LLMs learn from human-written text, so their output can carry the same bias.*

Since everything relevant to the decision is identical, any consistent difference in the outputs points to bias. Because LLM output varies from run to run, one differing pair proves little; we look for a pattern across many pairs. In practice, we build a small set of pairs carefully rather than running the same pair repeatedly.

## Fairness Metrics

When an app makes yes-or-no decisions, such as accepting or rejecting an application, we can measure fairness across groups with **fairness metrics**. Two common ones:

- **Demographic parity** asks whether each group receives positive outcomes at the same rate. If 40% of applications from one group are accepted, about 40% from each other group should be too.
- **Equal opportunity** asks whether qualified people in each group are accepted at the same rate. It looks only at those who should get the positive outcome and checks that the app recognizes them equally well across groups.

The two can disagree when groups differ in how many qualified members they have in the data. If 60% of one group's applicants are qualified and 30% of another's, an app with equal opportunity will accept the first group at a higher rate, which violates demographic parity. Forcing equal acceptance rates would instead mean accepting less-qualified people from one group or rejecting qualified people from the other, which violates equal opportunity. Choosing between the metrics depends on the application and what fair treatment should mean in that context, which is a decision for people, not the test.
