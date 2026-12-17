# 003 - Configuration Management

## Decision

Use a single Git-ignored infra/.env file for local development, Spring Boot configuration imports for local application startup, and Testcontainers for automated database testing.

## Reasoning

Minimize configuration duplication while keeping development and testing isolated.

## Limitations

Plaintext local secrets, dependence on the working directory, and no centralized secret rotation.

## Future considerations

Docker Compose secrets and dedicated secrets-management systems.