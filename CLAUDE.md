# CLAUDE.md

Project guidance for Claude Code when working in this repository.

## Rules — always apply

Before generating **any** code, tests, or logging, refer to and follow the rule files in
[.claude/rules/](.claude/rules/). These are mandatory standards, not suggestions:

- [java-code-style.md](.claude/rules/java-code-style.md) — Java naming conventions, file/method
  size limits, and design decisions (no magic values, no boolean parameters, cyclomatic
  complexity < 4 via Strategy pattern, `Optional` over `null`).
- [logging.md](.claude/rules/logging.md) — SLF4J usage, no `System.out.println`, no sensitive
  data, parameterized messages, required context fields, and bulk-operation logging.
- [testing.md](.claude/rules/testing.md) — test naming convention, JUnit `Assert`, and required
  unit/integration test coverage.

## Context

The problem statement / requirements for this assessment live in
[.claude/context/requirements.md](.claude/context/requirements.md). Read it before implementing
features to understand what is being built.

The prompt log lives in [.claude/context/ai-journal.md](.claude/context/ai-journal.md) — it
records what was prompted and when, a summary of the response, and whether the user accepted,
rejected, or challenged it. Append a new entry there after each interaction.
