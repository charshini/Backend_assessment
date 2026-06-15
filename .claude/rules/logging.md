# Logging Rules

These rules MUST be followed every time logging code is generated in this project.

## Framework

- Do **not** use `System.out.println` (or `System.err.println`).
- Use **SLF4J** for all logging.

## Sensitive data

- Do **not** log sensitive information, including **policy number** and **policy amount**.

## Message construction

- Do **not** concatenate strings during logging. Use SLF4J's parameterized placeholders (`{}`) instead, e.g. `log.info("processed user {}", userId)`.

## Required context fields

- Every log statement must include: **method**, **path**, **request ID (correlation ID)**, and **duration**.

## Bulk operations

- For bulk operations, log the **total count** and **page size**.
