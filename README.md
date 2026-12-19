# 🎲 Excuse Roulette

> A hands-on playground for learning system design, CI/CD, and modern Java by evolving a simple excuse generator into a more capable application.

## 🎯 Purpose

Excuse Roulette is a personal learning project, not a production service. Users select optional criteria such as **category** and **severity** to receive randomly selected excuses stored in a database.

The application provides a practical way to explore:

- Java 21, Spring Boot, persistence, and automated testing
- Clean architecture, useful abstractions, and design patterns
- CI/CD, containers, scaling, caching, and asynchronous processing
- Reliability, observability, and performance measurement
- Iterative, discussion-driven development with AI assistance

The guiding principle is simple: **demonstrate a problem before introducing the tool intended to solve it.**

## 🛠️ Technology Direction

| Area | Technology |
| --- | --- |
| Backend | Java 21, Spring Boot, Maven |
| Frontend | HTML, minimal CSS/JavaScript; potentially HTMX |
| Persistence | PostgreSQL, Spring Data JPA, Flyway |
| Testing | JUnit, Mockito, Testcontainers |
| CI/CD | GitHub Actions |
| Local infrastructure | Docker, Docker Compose |
| Development | IntelliJ IDEA, Windows/WSL |

Additional technologies are candidates for focused experiments, **not required components**:

- **Scaling:** Nginx, multiple application instances
- **Caching:** Redis
- **Messaging and scheduling:** RabbitMQ, background workers
- **Reliability and monitoring:** Rate limiting, circuit breakers, Prometheus, Grafana
- **Performance:** k6, database indexing and query analysis
- **Advanced design:** Replication, sharding, object storage, consistency
- **Code quality:** SonarQube for IDE; potentially OpenRewrite and other analyzers

## 🏗️ Architecture Principles

Start with a **modular monolith**, keeping responsibilities clear:

- **Controllers** handle HTTP requests and responses.
- **Services** implement application behavior.
- **Repositories** handle data access.
- **PostgreSQL** stores excuses and associated metadata.

Prefer testable business logic, small changes, and abstractions with an identifiable purpose. Design patterns may also be explored deliberately as learning exercises, with their trade-offs documented.

## 🧪 How We Learn

For each significant architectural experiment:

1. Implement a simple baseline.
2. Reproduce a limitation or failure.
3. Introduce a potential solution.
4. Test, measure, and compare the results.
5. Document what changed, what worked, and the trade-offs.

Synthetic load and simulated failures are welcome, but should be clearly identified as such.

## 💰 Cost and Hosting

**Target: €0 recurring infrastructure charges.**

Prefer local Docker Compose services, free/open-source tools, and GitHub Actions within applicable free allowances. Public hosting is not required. Verify licensing and free-tier limits before introducing external services.

Local hardware, electricity, and storage still have costs.

## 📚 Project Documentation

- [Current project status](docs/notes/current-project-status.md): completed work, open tasks, and next steps
- [Decisions](docs/decisions): technical choices and trade-offs
- [Experiments](docs/experiments): reproducible demonstrations and results
- [Notes](docs/notes): development commands, troubleshooting, and learning notes

## 📺 Inspiration

- [Give Me 27 Minutes, I'll Make CI/CD Click Forever](https://www.youtube.com/watch?v=ySw7u7Zn_P4) — Zachary Huang
- [Give Me 44 Minutes, I'll Make System Design Click Forever](https://www.youtube.com/watch?v=AhPWujejHCs) — Zachary Huang

---

*Start simple. Make problems visible. Learn why the solutions work.*
