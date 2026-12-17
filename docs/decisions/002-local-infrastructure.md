# 002 - Local Infrastructure

## Context

This is a personal learning project.
I want to explore infra and system design without any recurring costs.
The application should run mostly on a local Windows machine.

## Decision

Use Docker Desktop and Docker Compose to manage local infrastructure.

Initially:
- Spring Boot runs directly through Intellij
- PostgreSQL 18 runs in a Docker container
- Docker Compose is used to manage the database lifecycle
- A volume is used to persist the db data
- Environment variables provide connection settings

Infra config is stored in infra/.

## Reasoning

- Avoid paid cloud infra
- Easy local environment setup
- Infra components can be added as needed
- Keeps app development independent of containers.
- Provides practical experience with Docker.

## Configuration

The infra/ directory contains:

- compose.yaml: Infrastructure definitions
- .evn: Local env configuration (Included in .gitignore, must not be committed)
- .evn.example: Sample configuration for reference

Spring boot configurations is stored in: src/main/resources/application.properties

## Security

- Credentials must not be committed.
- .evn files are excluded through .gitignore.
- PostgreSQL is exposed only on localhost.

## Future Considerations

- Testcontainers for integration testing.
- Dockerizing the Spring Boot app.
- Separate dev and prod configurations.
- Docker Compose secrets
- More advanced secrets management.