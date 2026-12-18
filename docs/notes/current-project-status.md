# Project Status

## Completed

| Component                             | Status                                                                              |
|---------------------------------------|-------------------------------------------------------------------------------------|
| GitHub repository                     | Created (private)                                                                   |
| README and project documentation      | Established                                                                         |
| Spring Boot / Java 21 / Maven Wrapper | Configured                                                                          |
| Lombok                                | Added                                                                               |
| Docker Compose and local PostgreSQL   | Working                                                                             |
| Local configuration                   | Centralized in Git-ignored `infra/.env`                                             |
| Spring Boot database connection       | Working                                                                             |
| Flyway                                | Schema and demo seed migrations applied                                             |
| Testcontainers                        | PostgreSQL integration configured                                                   |
| Testing                               | Unit and integration test structure established; latest local `clean verify` passed |
| GitHub Actions                        | CI build and tests passing at last confirmed run                                    |
| Git branching                         | `dev` and `main` established                                                        |
| Database GUI                          | DBeaver connected                                                                   |
| Excuse domain                         | Entity, category/severity enums, and criteria record implemented locally            |
| Persistence                           | Repository and dynamic Specifications implemented locally                           |
| Repository integration tests          | Shared infrastructure and controlled test fixtures implemented locally              |

## In Progress

- [ ] Review and commit Excuse domain, Flyway, persistence, test, and documentation changes on `dev`.
- [ ] Push changes and confirm the latest GitHub Actions run passes.
- [ ] Merge the feature into `main` when ready.

## Next Milestone: Version 1 - Excuse Generation

- [ ] Implement the generation service and unit tests.
- [ ] Apply optional category and severity filters through the repository.
- [ ] Select one or more distinct random excuses in Java, with a default count of 1.
- [ ] Handle no matching excuses with the agreed humorous fallback, without masking database errors.
- [ ] Define REST endpoints and response DTOs.
- [ ] Build a minimal HTML page with filters, a Generate button, and results.
- [ ] Add controller and end-to-end integration tests as appropriate.

## Deferred

| Topic                                   | Status                                                             |
|-----------------------------------------|--------------------------------------------------------------------|
| Branch protection                       | Deferred while repository remains private                          |
| Advanced secrets management             | Deferred; local `.env` accepted for development                    |
| User submissions and saved preferences  | Future features                                                    |
| Composable excuses                      | Future feature                                                     |
| Additional quality tooling              | Revisit PMD, Spotless, OpenRewrite, ArchUnit, and others as useful |
| Scaling, caching, messaging, monitoring | Future demonstrable experiments                                    |