# Tech Stack

The technology stack for this Spring Boot application. Use these versions when generating
build files, dependencies, and configuration.

| Component | Version | Notes |
|-----------|---------|-------|
| JDK | **17** | Language level and runtime; Spring Boot 3.x baseline. |
| Spring Boot | **3.3.x** | Latest 3.3 line; compatible with the JDK 17 baseline. Spring Framework 6.1.x is pulled in transitively. |
| Build tool | **Maven 3.9.x** | Build and dependency management. |
| Database | **PostgreSQL 16.x** | Relational database. |
| PostgreSQL JDBC driver | managed by Spring Boot BOM | `org.postgresql:postgresql` (runtime); version comes from the Spring Boot dependency management. |
| DB migrations | **Flyway 10.x** | `flyway-core` + `flyway-database-postgresql`; version managed by the Spring Boot BOM. |
| Testing | **JUnit 5 (Jupiter) 5.10.x** | Latest JUnit 5; provided via `spring-boot-starter-test` and managed by the Spring Boot BOM. |

## Notes

- Versions marked "managed by the Spring Boot BOM" should be left unpinned in the build file so
  they align with the Spring Boot 3.3.x dependency management.
- Flyway 10 requires the separate `flyway-database-postgresql` module for PostgreSQL support.
