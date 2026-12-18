# Development Commands

Quick reference for useful commands for PowerShell through Intellij

## Maven

We use Maven Wrapper so all commands begin with .\mvnw.cmd

Base command for clean and verify: `.\mvnw.cmd clean verify`

Force dependency updates: `.\mvnw.cmd -U  clean verify`

| Command                                   | Behavior                               |
|-------------------------------------------|----------------------------------------|
| .\mvnw.cmd test                           | Run unit tests                         |
| .\mvnw.cmd verify                         | Run unit and integration tests         |
| .\mvnw.cmd verify -DskipITs               | Run unit tests, skip integration tests |
| .\mvnw.cmd package -DskipTests -DskipITs  | Build without executing tests          |
| .\mvnw.cmd package -Dmaven.test.skip=true | Skip test compilation and execution    |

## Java

Check JAVA_HOME: `echo $env:JAVA_HOME`

Add Java21 to Path (found from Intellij):

    $env:JAVA_HOME = "PATH_TO_JDK_21"
    $env:Path = "$env:JAVA_HOME\bin;$env:Path"

## Docker Compose

Run the following commands from the infra/ directory, otherwise we need to add extra flags.

Validate configuration (remove quiet flag to see specifics): `docker compose config --quiet`

If not in infra/ directory: `docker compose --env-file infra/.env -f infra/compose.yaml config`

Start PostgreSQL: `docker compose up -d`

Check container status: `docker compose ps`

View logs: `docker compose logs postgres`

Stop containers: `docker compose stop`

Stop and remove containers (preserving the volumes): `docker compose down`

## PostgreSQL

Connect to the db form the infra/ dir: `docker compose exec postgres psql -U excuse_app -d excuse_roulette`

Exit with \q.

## CI/CD

The workflow executes the following on push to dev or PR to main: `./mvnw --batch-mode --no-transfer-progress verify`