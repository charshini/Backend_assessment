# Java Code Style Rules

These rules MUST be followed every time Java code is generated in this project.

## Naming conventions

- Use standard Java conventions:
  - `camelCase` for methods and variables
  - `PascalCase` for class and interface names
  - `UPPER_SNAKE_CASE` for constants
  - `lowercase` for package names

## Size limits

- A file must not exceed **100 lines**.
- A method must not exceed **50 lines**.

## Design decisions

- Do **not** use magic numbers or magic strings — extract them into named constants.
- Do **not** use boolean parameters in a method — it violates the Single Responsibility Principle (SRP). Split into separate methods or use a type/enum instead.
- Keep **cyclomatic complexity < 4**. Avoid long `if-else` / `switch-case` chains because they violate the Open/Closed Principle (OCP). Use the **Strategy pattern** instead.
- A method that throws an exception must **not** also have a return value on the throwing path.

## Null handling

- Use `Optional` instead of `null` wherever applicable.
