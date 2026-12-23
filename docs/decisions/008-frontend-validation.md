# 008 - Frontend Form Validation

## Context

Excuse Roulette uses a server-rendered Thymeleaf frontend.

The initial generation controller accepted individual request
parameters for category, severity, and count.

Although the HTML form restricted normal user input,
requests could bypass those restrictions through manually
constructed URLs or HTTP clients.

Invalid values could result in unhandled exceptions and
HTTP 500 responses.

We wanted to handle invalid requests without redirecting
users away from the generator.

## Decision

Use a dedicated `ExcuseGenerationForm` object for HTTP
request binding.

Apply Jakarta Bean Validation constraints to the form.

Use Spring MVC's `@ModelAttribute`, `@Valid`, and
`BindingResult` to process submitted values and collect
validation errors.

When validation fails:

- Return HTTP 400.
- Render the existing `index` Thymeleaf template.
- Display errors beside the corresponding fields.
- Include rejected values in the error messages where available.
- Preserve Spring's existing message-resolution mechanism.
- Limit the displayed length of rejected values.

Use Spring's `MessageSource` and request `Locale` to resolve
human-readable validation messages.

Keep error-message definitions in `messages.properties`
or Bean Validation annotations.

Use Thymeleaf's escaped text rendering for user-controlled
values.

## Reasoning

A dedicated form object separates HTTP input concerns
from the application's domain and service contracts.

`BindingResult` provides a consistent mechanism for
handling both type-conversion and validation failures.

Field-specific errors improve usability because users
can identify which input needs correction.

Rendering the existing template avoids unnecessary
redirects and preserves the form context.

Using Spring's message-resolution infrastructure avoids
hardcoding conversion-error messages in the controller.

## Alternatives Considered

### Individual Request Parameters

Keep separate `@RequestParam` arguments and handle
conversion and validation exceptions.

Rejected because preserving form state and displaying
field-specific errors becomes less convenient.

### Custom Exceptions

Introduce specific exceptions for invalid generation
parameters.

Rejected because Spring already provides appropriate
binding and validation mechanisms.

### Dedicated Error Page

Redirect or render a separate error page for invalid input.

Rejected because ordinary validation errors should be
correctable within the existing form.

## Consequences

- The web layer contains a dedicated form model.
- The controller handles validation results before calling
  the generation service.
- Validation messages can be customized independently
  of the controller.
- The existing service-level validation remains in place
  to protect non-HTTP callers.
- The controller contains a small amount of presentation
  logic for formatting rejected values.

## Future Considerations

- Extract validation-message formatting if it becomes
  necessary across multiple forms.
- Introduce localization if multiple languages are supported.
- Revisit form validation if the application introduces
  more complex user input.