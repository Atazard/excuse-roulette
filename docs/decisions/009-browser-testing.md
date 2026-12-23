# 009 - Browser Testing Strategy

## Context

Excuse Roulette already uses unit tests and Spring Boot
integration tests.

MockMvc integration tests verify the controller, service,
repository, validation, and Thymeleaf rendering.

However, MockMvc does not execute the application through
a real browser.

We wanted additional confidence that users could interact
with the generated HTML successfully.

Selenium was considered because of previous experience
with the framework.

Playwright was selected as an opportunity to explore
modern browser automation.

## Decision

Use Playwright for Java with JUnit Jupiter.

Initially:

- Use Chromium.
- Run browsers headlessly during automated testing.
- Execute E2E tests through Maven Failsafe.
- Start Spring Boot on a random HTTP port.
- Use PostgreSQL Testcontainers.
- Manage browser-test fixtures explicitly.
- Run browser tests through GitHub Actions.

Keep the browser test suite small and focused on complete
user workflows.

## Testing Responsibilities

### Unit Tests

Verify individual components and business logic.

### Integration Tests

Verify Spring MVC request handling, validation,
persistence, filtering, and Thymeleaf rendering.

### Browser E2E Tests

Verify behavior requiring an actual browser.

Initially, cover:

1. Successful generation through the HTML form.
2. Native browser validation preventing an invalid
   count submission.

Avoid duplicating every integration-test scenario
in browser tests.

## Browser Lifecycle

Use Playwright's resource-management APIs.

Each test creates:

- A Playwright instance.
- A Chromium browser.
- An isolated BrowserContext.
- A browser page.

Use Java try-with-resources to ensure resources
are closed after execution.

## Test Data

Reuse `ExcuseSamples` where appropriate.

Browser tests explicitly prepare and clean up
their database fixtures.

Do not rely on test-managed transaction rollback
for real HTTP requests.

The current approach assumes sequential execution.

## CI Integration

Install Playwright Chromium and its Linux dependencies
before Maven verification.

Keep E2E tests within the existing Maven Failsafe
and GitHub Actions pipeline.

No separate browser-testing workflow is required.

## Reasoning

Playwright provides:

- Real-browser automation.
- Automatic waiting and retrying assertions.
- Browser-context isolation.
- Semantic element locators.
- Screenshots, tracing, and video recording.
- Support for multiple browser engines.

Java integration allows browser tests to remain within
the existing Maven and JUnit ecosystem.

A small E2E suite provides confidence in user workflows
without unnecessarily increasing execution time.

## Alternatives Considered

### Selenium

A mature browser automation framework with Java support.

Not selected because Playwright provides a useful
opportunity to explore alternative browser automation
APIs and built-in waiting behavior.

### MockMvc Only

Continue relying exclusively on existing integration tests.

Not selected because MockMvc cannot verify native browser
behavior such as HTML constraint validation.

### Larger E2E Suite

Test every combination of category, severity, and count.

Rejected because those combinations are already covered
more efficiently by integration tests.

## Trade-offs

- Browser tests are slower than unit tests.
- Browser binaries and operating-system dependencies
  must be installed in CI.
- Real HTTP tests require explicit database isolation.
- Browser automation can experience environment-related
  failures.
- Playwright introduces an additional test dependency.

## Future Considerations

- Playwright traces and screenshots for failed CI tests.
- Firefox and WebKit execution.
- Improved fixture isolation for parallel testing.
- Browser-context lifecycle reuse.
- Video recording and slowed execution for demonstrations.
- Exploring E2E tests as executable user documentation.

Do not introduce a Page Object Model or additional
testing abstractions until repeated test code demonstrates
a concrete need.