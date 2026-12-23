# Project Status

## Completed / Confirmed

| Area | Status |
| --- | --- |
| Repository | Public GitHub repository; `main` and development branches exist |
| Development | Java 21, Spring Boot 4.2.1, Maven Wrapper, IntelliJ IDEA |
| Database | PostgreSQL 18 via Docker Compose; DBeaver connection working |
| Local configuration | Git-ignored `infra/.env`; secrets management deferred |
| Schema/data | Flyway schema and demo seed migrations, including V3 |
| Domain | Excuse entity, enums with labels, and `ExcuseCriteria` record |
| Persistence | Spring Data JPA repository and composable Specifications |
| Service | Generation service and uniform random selection strategy with shared abstract strategy |
| Frontend | Spring MVC and Thymeleaf generation form |
| Validation | Bean Validation, form binding, and field-specific error messages |
| Tests | JUnit, Mockito, MockMvc, PostgreSQL Testcontainers, and Playwright |
| CI | GitHub Actions executes Maven `verify`, including Chromium browser tests |
| Code quality | SonarQube for IDE; CodeQL experimentation in GitHub Actions |

## Basic Frontend and Generation

The `basic-frontend` feature is implemented and awaiting final review and merge.

### Generation

- [x] Implement the GET generation handler.
- [x] Connect the controller to `ExcuseService`.
- [x] Support optional category and severity filters.
- [x] Support configurable generation count, defaulting to 1.
- [x] Render selected excuses using Thymeleaf.
- [x] Preserve selected form values after submission.
- [x] Display the humorous fallback when no excuses match.
- [x] Keep infrastructure failures distinct from empty results.

### Validation

- [x] Introduce `ExcuseGenerationForm`.
- [x] Validate requests using Jakarta Bean Validation.
- [x] Handle binding and validation errors through `BindingResult`.
- [x] Return HTTP 400 for invalid requests.
- [x] Redisplay the generator form without redirecting.
- [x] Display field-specific validation errors.
- [x] Include rejected values in error messages.
- [x] Resolve messages through Spring's `MessageSource`.
- [x] Limit the displayed length of rejected values.
- [x] Render user-controlled values using Thymeleaf HTML escaping.

### Automated Testing

- [x] Unit tests for domain validation, service behavior, and selection.
- [x] Repository integration tests using PostgreSQL Testcontainers.
- [x] MockMvc integration tests for generation and validation.
- [x] Playwright Chromium E2E test for successful generation.
- [x] Playwright Chromium E2E test for browser-side count validation.
- [x] Integrate Playwright browser installation into GitHub Actions.

### CI Verification

The GitHub Actions pipeline has successfully completed with
Playwright tests included.

One intermittent Chromium `ERR_NETWORK_CHANGED` failure occurred
during CI execution. A subsequent rerun passed.

No configuration change is currently planned.
Investigate if the failure becomes recurring.

## Current Design Notes

### Generation Count

No maximum generation count is enforced.

The service rejects counts below 1.

The selection strategy limits the number of returned excuses
to the number of available distinct candidates.

This is sufficient for the current dataset and project scope.

### Excuse Uniqueness

The abstract selection strategy uses Java equality to remove
duplicate candidates.

The `Excuse` entity does not currently implement custom
`equals()` and `hashCode()` methods.

Consequently, distinct Java objects representing the same
database record are not necessarily considered equal.

The current repository query and selection implementation
do not require additional deduplication logic.

### E2E Test Isolation

Browser tests use a real Spring Boot HTTP server and
PostgreSQL Testcontainers.

Test fixtures are explicitly inserted and removed.

Tests currently execute sequentially.

The existing isolation approach is considered sufficient
for the current suite.

## Future Considerations

### Testing

- Investigate recurring Playwright networking failures if necessary.
- Revisit E2E database isolation if tests become parallel.
- Consider Playwright tracing and screenshots for CI failures.
- Explore browser test recordings as executable user documentation.
- Consider additional browser engines when justified.

### Generation

- Revisit entity equality and database-identity-based deduplication
  if future selection strategies require it.
- Consider a maximum generation count if performance or usability
  problems emerge.
- Compare Java-side and database-side random selection.
- Explore popularity-based and recent-history-aware selection.

### Architecture and Infrastructure

- User submissions and saved preferences.
- Dockerizing the Spring Boot application.
- Advanced secrets management.
- Load balancing, caching, messaging, and scheduling.
- Monitoring and performance experiments.

### Code Quality

- Evaluate the results of the CodeQL experiment.
- Explore OpenRewrite, PMD, Spotless, and ArchUnit.
- Consider additional CI quality gates when justified.
