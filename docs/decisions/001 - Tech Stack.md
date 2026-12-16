# 001 - Technology Stack

## Status

Accepted

## Context

A modern Java application to explore system design, CI/DC and dockerization concepts.

## Decision

Use Java 21, Spring Boot, Maven and PostgreSQL.

## Reasoning

Java 21 provides modern language features and is the version we will eventually migrate to in my job.
Spring Boot for simplified application development.
Maven for familiar build tooling.
PostgreSQL for persistence requirements.

## Alternatives

Other modern Java versions
Gradle
Kotlin
Other relational DBs

## Consequences

DB management and possibility of migrations