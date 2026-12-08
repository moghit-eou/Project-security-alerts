# Contributing

Rules for everyone on this repo: teammates and the AI assistants they use (Claude, Copilot, Cursor...).

## Golden rules

1. **Never push to `main`.** It is protected. Every change goes through a pull request (PR).
2. **One branch = one PR = one change.**
3. **Always start from an up-to-date `main`.**
4. **It must run before you open a PR:** `docker compose up --build` starts with no errors.
5. **Never commit secrets** (passwords, tokens, API keys). Use environment variables or a `.env` file that is not committed.

## Workflow

Names in `< >` are placeholders. Replace them with your own (see "Branch names" below).

```bash
# 1. Sync with GitHub
git checkout main
git pull origin main

# 2. Create your branch
git checkout -b <type>/<short-description>

# 3. Work, then commit
git add .
git commit -m "<type>: <what it does>"

# 4. Before pushing, bring in the latest main (fix conflicts if any) and check it runs
git pull origin main
docker compose up --build

# 5. Push, then open a PR into main on GitHub (or: gh pr create)
git push -u origin <your-branch-name>
```

After the PR is merged: `git checkout main && git pull`, then delete your branch.

## Branch names

Format: `<type>/<short-description>`, lowercase with hyphens.
If the change is for an issue, you can add its number: `<type>/<issue-number>-<short-description>`.

Types: `feature`, `fix`, `refactor`, `test`, `docs`, `chore` (build, Docker, dependencies, config).

Examples only, pick a name that describes your own change:
`feature/alert-list-endpoint`, `fix/7-login-redirect` (for issue #7), `docs/update-readme`

## Commit messages and PR titles

Format: `<type>: <what it does>`, imperative, under 60 characters.
Types: `feat`, `fix`, `refactor`, `test`, `docs`, `chore`.

- Good: `feat: add endpoint to list alerts`, `fix: handle null user in AlertService`
- Bad: `update`, `changes`, `final version`, `fixed stuff`

## PR description

GitHub fills in the template automatically. Keep it short.
In "Why", write `Closes #<number>` only if there is an issue. No issue? One sentence explaining why is enough.

Example:

```markdown
## What
- Added `GET /api/alerts` returning all alerts

## Why
Users need to see all alerts in one place. Closes #12

## How to test
1. `docker compose up --build`
2. Open http://localhost:8080/api/alerts
```

## Issues

- **Issues are optional.** You can open a PR without one, for example for a small fix.
- **Big change, bug report or idea?** Open an issue first so the team can discuss it.
- **Taking an issue?** Comment "I'm working on this" or assign yourself, so nobody duplicates work.
- **PR for an issue?** Write `Closes #<number>` in the PR description. The issue closes automatically when the PR is merged. Use `Refs #<number>` if the PR only does part of it.

## Reviews

- Wait for at least one teammate's approval before merging.
- To answer review comments, fix the code and push again to the same branch. The PR updates itself.

## Project notes

- Everything runs with **Docker and Docker Compose**. You only need Docker installed, no local Java or Maven.
- Start: `docker compose up --build`. Stop: `docker compose down`.
- Java 17, Spring Boot. Base package: `com.example.classprojectjava`.

## For AI assistants

If you are an AI assistant working in this repo:

- Read this whole file before changing anything, and follow it.
- Never commit or push to `main`. Run `git pull origin main`, then create a branch named after the task using the format above. Never reuse the example names.
- Keep changes limited to the task. Do not reformat, rename or move unrelated code.
- Do not add dependencies to `pom.xml` unless the task needs them, and say why in the PR.
- Check that `docker compose up --build` starts with no errors before pushing. If it fails, do not push; report the error to the user.
- Write the PR title and description with the formats above, including `Closes #<number>` when there is an issue.
- Never commit secrets, `.env` files, `target/` or IDE folders.
- If the task is unclear, ask the user instead of guessing.
