# 005 - Code Quality and Static Analysis

## Context

Excuse Roulette is intended to explore modern Java
development practices, including code quality,
maintainability, and architectural design.

We want tools that help identify potential bugs,
encourage good practices, and improve code quality
without introducing unnecessary complexity.

## Decision

Initially, use **SonarQube for IDE** within IntelliJ IDEA.

The plugin provides:
- Static code analysis during development.
- Detection of potential bugs and code smells.
- Security-related warnings.
- Suggestions for improving maintainability.
- Explanations of coding rules and recommended practices.

No additional Maven plugins, servers, or CI checks
will be introduced at this stage.

## Reasoning

- Provides immediate feedback while writing code.
- Requires minimal configuration.
- Encourages learning Java best practices.
- Does not increase CI execution time.
- Does not introduce additional infrastructure costs.

## Principles

- Understand recommendations before applying them.
- Prioritize correctness, security, and maintainability.
- Avoid blindly following subjective style rules.
- Treat static analysis as complementary to testing.
- Introduce stricter enforcement only when justified.

## Limitations

- Analysis currently runs locally in IntelliJ.
- Code quality checks are not enforced by CI.
- Static analysis cannot guarantee correct business logic.
- Some findings may be false positives or subjective.

## Future Considerations

### OpenRewrite
Explore automated code transformations, refactoring,
Java modernization, and Spring Boot best practices.

### PMD
Introduce configurable static analysis rules
and potentially enforce them through Maven and CI.

### Spotless
Automate Java formatting and import organization.

### SpotBugs
Detect potential bugs through bytecode analysis.

### ArchUnit
Enforce architectural boundaries and dependency rules
through automated tests.

### SonarQube Community Build
Explore centralized analysis, quality profiles,
quality gates, and code quality dashboards.

### Additional Quality Practices
- Code coverage reporting with JaCoCo.
- Dependency vulnerability scanning.
- Automated quality checks in GitHub Actions.
- Establishing quality thresholds for new code.

## Revisit When

- The application has enough business logic to evaluate
  meaningful static analysis findings.
- We want consistent quality enforcement in CI.
- We begin exploring automated refactoring.
- Architectural complexity increases.