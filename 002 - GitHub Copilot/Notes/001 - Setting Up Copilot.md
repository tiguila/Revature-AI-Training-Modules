# Setting Up Copilot

**GitHub Copilot** is an AI coding assistant that runs inside the editor. In this course we use it in VS Code on the free plan, **Copilot Free**.

## Installing and Signing In

Copilot is built into current versions of VS Code, so there's nothing to install. It works through a GitHub account: once we click the **Accounts** icon at the bottom of the left-hand bar, choose **Sign in to use Copilot** and sign in with GitHub, Copilot's features become available in the editor and the chat view. An account with no Copilot plan is enrolled in Copilot Free automatically.

The account matters because Copilot is licensed per GitHub account, not per machine or editor. The plan attached to the account, such as Free or a paid plan, determines which features we get, how much we can use them and which models are available. Two people using the same version of VS Code can see different capabilities because their accounts are on different plans.

## Copilot Free Limits

Copilot Free gives every account a monthly allowance rather than unlimited use:

- **Inline completions** are capped at a fixed number per month.
- **Chat and agent requests** draw from a limited monthly allowance.
- **Model choice** is fixed to automatic model selection, so Copilot picks the model for each request.

Agent requests tend to use the allowance fastest, because a single task can involve many steps of model work. Long conversations and large attached files also add up.

## Checking Remaining Usage

VS Code shows Copilot's status, including how much of the monthly allowance remains, from the Copilot icon in the status bar. We check it before starting a larger task, especially anything in agent mode. Running out partway through a multi-step task leaves the work half done, and the allowance doesn't reset until the next month.

This is also why the habits from the previous unit matter here: a well-specified prompt, the right context and small, focused requests all stretch a limited allowance further.
