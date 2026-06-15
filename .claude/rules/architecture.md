# Architecture Rules

These rules define the layered package structure. All generated code MUST be placed in the
correct layer, and dependencies MUST flow inward toward the `domain` layer.

## Package structure

Root package: `com.chubb.assessment`

```
api/
  controller/                     REST controllers; thin, no business logic.
  dto/request/                    Inbound request DTOs.
  dto/response/                   Outbound response DTOs.
  mapper/                         Boundary mappers between DTOs and domain models.
      RequestDtoToDomain          Maps inbound request DTOs -> domain models.
      DomainResponseDto           Maps domain models -> outbound response DTOs.
  exception/                      Global @RestControllerAdvice handler + error responses.
domain/
  models/                         Pure domain models; no framework/persistence annotations.
  exception/                      Domain/business exceptions (e.g. not-found, validation).
service/                          Business logic; orchestrates domain + infrastructure.
infrastructure/
  persistence/repository/         Spring Data repositories.
  persistence/entity/             JPA entities (persistence-only, not domain models).
  persistence/mapper/             Mappers between entities and domain models.
      EntityToDomain              Maps JPA entities <-> domain models.
  cache/                          Cache adapters and configuration.
config/                          Spring configuration / beans.
common/                          Cross-cutting concerns: logging, correlation ID, etc.
```

## Dependency rules

- `domain` is the core and depends on nothing else in the application.
- `service` depends on `domain` and on `infrastructure` abstractions.
- `api` depends on `service` and `domain`; it must not access `infrastructure` directly.
- `infrastructure` depends on `domain` (for mapping entities to/from domain models).
- Entities (`infrastructure/persistence/entity`) and DTOs (`api/dto`) must never be used as
  domain models — always map across the boundary via the dedicated mappers.
