# Testing Rules

These rules MUST be followed every time tests are generated in this project.

## Test naming conventions

- Test method names use `camelCase` segments delimited by `_`, in the form:
  `nameOfTheTest_whatYouAreTesting_outcome`
  e.g. `findPolicy_whenPolicyMissing_throwsNotFound`.

## Assertions

- Use **JUnit `Assert`** for assertions.

## Test coverage

- Generate **unit tests** for **services** and **controllers**.
- Generate **integration tests**, including the **database** layer.
