# Development Commands

Commands below assume **Windows PowerShell** and the Maven Wrapper.

## Maven (repository root)

```powershell
.\mvnw.cmd -version
.\mvnw.cmd test                             # Unit tests only
.\mvnw.cmd clean verify                     # All tests, including Testcontainers ITs
.\mvnw.cmd verify -DskipITs                 # Skip integration tests
.\mvnw.cmd package -DskipTests -DskipITs    # Skip executing tests
.\mvnw.cmd -U clean verify                  # Retry dependency updates
```

> **Before `verify`: Start Docker Desktop.** Testcontainers needs a running Docker engine.

## Java

```powershell
java -version
.\mvnw.cmd -version
echo $env:JAVA_HOME
```

Both Java and Maven should use Java 21. Prefer a permanent Windows user-level `JAVA_HOME`/`Path` configuration to daily manual changes.

## Docker Compose (from `infra/`)

```powershell
cd infra
docker compose config --quiet
docker compose up -d
docker compose ps
docker compose logs postgres
docker compose stop
docker compose down
```

`docker compose down -v` **deletes the database volume**. From the repository root, use `docker compose --env-file infra/.env -f infra/compose.yaml ...` instead.

## PostgreSQL (from `infra/`)

```powershell
docker compose exec postgres psql -U excuse_app -d excuse_roulette
```

```sql
SELECT current_database(), current_schema();
SELECT version, description, success FROM flyway_schema_history ORDER BY installed_rank;
SELECT category, severity, COUNT(*) FROM excuses GROUP BY category, severity ORDER BY category, severity;
```

Use `\q` to exit. DBeaver Community is available for visual inspection.

## Spring Boot / Thymeleaf

- Run the application with the `dev` Spring profile from IntelliJ.
- Browse to `http://localhost:8080/`.
- `application-dev.properties` loads `db/migration` and `db/data` and disables Thymeleaf template caching.
- `application-test.properties` loads only `db/migration`.
- Local database values come from `infra/.env`; do not commit the file.

## Git and CI

```powershell
git status
git branch --show-current
git push
```

CI is intended to run Maven `verify` on pushes to any branch and on pull requests targeting `main`. Check the actual committed `.github/workflows/ci.yml` before assuming the updated trigger is active.
