# Instructions for Claude

Follow the rules in CONTRIBUTING.md (imported below) for every task in this repo.

@CONTRIBUTING.md

Most important:
- Never commit or push to `main`. Pull `main`, then create a branch `<type>/<short-description>` named after the task (add the issue number only if there is an issue; never reuse the example names).
- Check that `docker compose up --build` starts with no errors before pushing.
- PR title: `<type>: <summary>`. PR body follows `.github/pull_request_template.md`. Add `Closes #<number>` only when there is an issue; PRs without an issue are fine.
