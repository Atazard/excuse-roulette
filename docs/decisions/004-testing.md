# 003 - Testing and Database Configuration

## Context

The application requires PostgreSQL for persistence.

Initially, database credentials were duplicated between Docker Compose and IntelliJ run configurations.

Automated tests also depended on the development database.

## Decision

### Local Development

- Use `infra/.env` for local configuration.
- Keep `.env` excluded from Git.
- Import local configuration through Spring Boot.
- Run PostgreSQL using Docker Compose.

### Automated Testing

- Use Testcontainers with PostgreSQL.
- Use Spring Boot's `@ServiceConnection` integration.
- Keep tests independent of development database credentials.
- Run the same tests locally and in GitHub Actions.

### Secrets Management

Dedicated secrets management is deferred.

Potential future experiments:
- Docker Compose secrets
- Environment-specific secret injection
- Secret rotation
- Centralized secrets management

## Reasoning

This approach minimizes configuration duplication
while maintaining isolated, reproducible tests.

## Tradeoffs

- Local credentials remain stored in plaintext.
- Integration tests require Docker.
- Container startup increases test execution time.
- The local configuration import depends on the working directory.

## Future Considerations

- Spring profiles
- Dedicated integration-test lifecycle
- Database migration testing
- Secrets management