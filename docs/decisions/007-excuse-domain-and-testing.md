# 007 - Excuse Domain, Persistence, and Testing

## Scope
Build the first database-backed Excuse feature, with a testable domain model and dynamic filtering. The frontend and generation service are separate follow-up work.

## Decisions

### Domain model
- Store complete excuses, each with text, one category, and one severity.
- Represent category and severity as Java enums.
- Represent optional filters with an immutable `ExcuseCriteria` record. Null category/severity means no restriction.
- Use Lombok to reduce boilerplate and experiment with `@Builder`.
- Do not rely on the builder to validate required fields. Declare constraints using Jakarta Bean Validation and validate at appropriate boundaries; retain database `NOT NULL` constraints.
- Keep the JPA column mappings explicitly aligned with Flyway's schema. Java field names need not match SQL column names.

### Persistence and migrations
- PostgreSQL is the database; Flyway owns schema changes.
- Keep already-applied versioned migrations unchanged. Add new migrations for subsequent schema or seed-data changes.
- Keep schema migrations and demo seed data in separate locations so integration tests can load only schema.
- Use Spring Data JPA `Specification` predicates to compose optional category and severity filters, executed by the repository in PostgreSQL.
- Select random excuses in Java after retrieving matching records. Consider database-side selection later as a measured experiment.

### Tests
- Use JUnit Jupiter and Jakarta Bean Validation for focused unit tests. Assert the field and useful validation message, not merely the existence of a violation.
- Use Maven Surefire for `*Test` unit tests and Failsafe for `*IT` integration tests.
- Run `mvnw.cmd test` for unit tests locally and `mvnw.cmd verify` for the complete suite, including CI.
- Integration tests use Testcontainers PostgreSQL and the `test` Spring profile, not the development database.
- Centralize shared integration-test infrastructure in `BaseIT` and `PostgresTestConfiguration`.
- Keep entity-specific fixtures and `@BeforeEach` setup in the relevant repository test (or a dedicated fixture factory), rather than in generic `BaseIT`.
- Insert known fixtures per test and roll them back via test transactions. Do not depend on demo seed records.
- Test Specifications through repository integration tests, including no filters, each filter, combined filters, and no matches.

## Trade-offs and follow-ups
- Builder construction can produce an invalid object until Bean Validation is invoked. Validate HTTP request DTOs with `@Valid` when user submission is introduced.
- Loading all matching rows into memory is simple for Version 1 but may not scale; measure before optimizing.
- A shared `BaseIT` simplifies configuration, but avoid turning it into an entity-specific superclass.
- Mockito's dynamic-agent warnings are separate from database failures; review explicit agent configuration later.
- Explore Strategy, Adapter, and other patterns where they make a useful comparison, without mandating an interface for every class.

## Naming conventions
- Flyway versioned migrations: `V<version>__<description>.sql` (tool convention; configurable).
- Unit tests: `*Test.java`; integration tests: `*IT.java` (Maven plugin discovery conventions).
- Java implementation suffix `Impl`: a project preference when a separate interface is justified, not a Spring requirement.
