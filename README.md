# 🎲 Excuse Roulette

> A hands-on playground for learning system design, CI/CD, and modern Java by evolving a simple excuse generator into a more capable application.

![Status](https://img.shields.io/badge/status-planning-yellow)
![Java](https://img.shields.io/badge/Java-21-orange)
![Cost](https://img.shields.io/badge/target_cost-%E2%82%AC0-brightgreen)

## 🎯 Goals

The application is a learning vehicle, not a production service. Each new technology should solve a problem we can demonstrate, test, and measure.

- Build with **Java 21**, **Spring Boot**, and **PostgreSQL**.
- Practice clean separation of concerns and automated testing.
- Explore CI/CD, scaling, caching, messaging, scheduling, and reliability.
- Keep **recurring infrastructure costs at €0** by running services locally wherever possible.
- Explore an iterative, discussion-driven approach in collaboration with AI tooling.

## ✨ Features

### Version 1

- [ ] Create and persist excuses in PostgreSQL.
- [ ] List and filter excuses by category.
- [ ] Retrieve a random excuse.
- [ ] Use a minimal HTML interface to interact with the application.
- [ ] Unit-test business logic independently of persistence.
- [ ] Add integration tests for database operations.

### Possible future features

- Excuse ratings, popularity, and generation history
- Scheduled excuse generation and notifications
- Asynchronous submission processing
- File attachments and usage statistics

These are ideas, not fixed requirements. Features will be chosen to support specific learning experiments.

## 🛠️ Technology Stack

| Area | Technology |
| --- | --- |
| Backend | Java 21, Spring Boot |
| Frontend | HTML, minimal CSS/JavaScript; possibly HTMX later |
| Database | PostgreSQL |
| Testing | JUnit 5, Mockito, Testcontainers |
| CI/CD | GitHub Actions |
| Containers | Docker, Docker Compose |
| Load balancing | Nginx |
| Caching | Redis |
| Messaging | RabbitMQ |
| Monitoring | Prometheus, Grafana |
| Load testing | k6 |
| Development | IntelliJ IDEA, Docker Desktop, Windows/WSL |

> [!NOTE]
> This is a **planned stack**, not a list of implemented dependencies. Infrastructure will be added gradually.

## 🏗️ Architecture

Start with a **modular monolith** and clear responsibilities:

- **Controllers:** HTTP requests and responses
- **Services:** Business rules and use cases
- **Repositories:** Persistence abstraction
- **PostgreSQL:** Stored excuses and related data

Business logic should be testable without starting the database. Avoid microservices and abstractions that do not yet solve a concrete problem.

## 🗺️ Roadmap

| Phase | Focus | Topics |
| --- | --- | --- |
| **1. Foundation** | Working application | REST, PostgreSQL, dependency injection, unit/integration tests, HTML |
| **2. CI/CD** | Automated delivery | GitHub Actions, PR checks, Docker builds, deployment, rollback |
| **3. Scaling** | Performance under load | Stateless instances, Nginx, indexing, Redis |
| **4. Background work** | Async and scheduled tasks | RabbitMQ, scheduling, retries, idempotency |
| **5. Reliability** | Handling failures | Rate limits, timeouts, circuit breakers, Prometheus, Grafana |
| **6. Advanced design** | Distributed-system experiments | Replication, sharding, object storage, consistency |

## 🧪 How We Learn

For each major concept:

1. Implement the simplest working version.
2. Reproduce a limitation or failure.
3. Introduce a solution and explain its trade-offs.
4. Test and measure the change.
5. Record the result and any architectural decisions.

Favor small, independently testable changes over implementing the entire roadmap at once.

## 💰 Cost and Hosting

**Target: €0 recurring infrastructure charges.**

- Run the app, PostgreSQL, and supporting services locally with Docker Compose.
- Use free/open-source tools and GitHub Actions within applicable free allowances.
- Avoid paid cloud hosting; public access is not required.
- Verify free-tier limits and licenses before adopting external services.

Local hardware, storage, and electricity still have costs.

## 📺 Inspiration

- [Give Me 27 Minutes, I'll Make CI/CD Click Forever](https://www.youtube.com/watch?v=ySw7u7Zn_P4) — Zachary Huang
- [Give Me 44 Minutes, I'll Make System Design Click Forever](https://www.youtube.com/watch?v=AhPWujejHCs) — Zachary Huang

## 📌 Status and Next Steps

**Current status: Planning.** No implementation is assumed yet.

- [ ] Finalize the Version 1 domain model.
- [ ] Design the initial PostgreSQL schema.
- [ ] Define API endpoints and frontend interaction.
- [ ] Choose Maven or Gradle and organize packages.
- [ ] Set up Spring Boot, local PostgreSQL, and tests.
- [ ] Implement the first end-to-end feature.

---

*Start simple. Make problems visible. Learn why the solutions work.*
