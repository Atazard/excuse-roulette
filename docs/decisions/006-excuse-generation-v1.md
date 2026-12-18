# 006 - Version 1 Excuse Generation

## Status
Accepted for Version 1 design; implementation pending.

## Decisions

1. **Complete excuses:** Store complete excuse sentences in PostgreSQL, not hardcoded JavaScript or composable sentence fragments.
2. **Metadata:** Each excuse has a category and a severity, alongside its identifier and text.
3. **Enums:** Represent category and severity as Java enums initially. Their exact values and severity definitions will be finalized during domain design.
4. **Explicit filters:** The user chooses category and severity before generating excuses. Saved preferences are deferred.
5. **Java-side selection:** Query PostgreSQL for all excuses matching the criteria, then select randomly in Java. Start with uniform random selection, without repetition within one response.
6. **Seeded data:** Populate the initial excuse catalog through versioned seed data or database migrations. User submissions are deferred.
7. **Future preferences and submissions:** Authentication, persistent user preferences, user-submitted excuses, and composable generation are out of scope for Version 1.
8. **Multiple results:** Design selection so the caller can eventually request multiple distinct excuses (for example, three) from the same matching set. Exact API and maximum count remain open.
9. **No-match fallback:** If no excuse matches, return the playful message **"The excuse generator wasn't working."** Treat this as a fallback response, not as a stored or randomly selected excuse.

## Initial Generation Flow

1. Receive the selected category and severity.
2. Validate the requested criteria.
3. Query the repository for matching excuses.
4. If there are matches, select the requested number of distinct excuses in Java, up to the available count.
5. If there are no matches, return the fallback response.

The initial UI can request one excuse; multi-result selection can be added without changing the basic repository query.

## Tradeoffs and Caveats

- Loading every matching excuse into Java memory is simple and testable but may become inefficient with a large catalog. Keep it as the baseline for a later measured optimization experiment.
- The fallback must be distinguishable from a successful database result. It must **not** hide database errors, timeouts, or other infrastructure failures.
- Define behavior when the requested count exceeds available matches, and establish a sensible upper bound before exposing multi-result requests.
- Randomness should be injectable or otherwise controllable in unit tests so results are deterministic under test.

## Testing Goals

- Filters return only matching categories and severities.
- Selection returns an eligible excuse and no duplicate excuses in a single multi-result response.
- No matches return the designated fallback.
- Database failures propagate as errors rather than becoming the fallback.
- Edge cases cover zero/invalid counts and fewer matches than requested once multi-result selection is implemented.

## Future Experiments

- Weighted randomness and exclusion of recently generated excuses.
- Database-side random selection versus Java-side selection, measured under larger datasets.
- Saved preferences and user-submitted excuses.
- Composable excuses.

## Project-wide Experiment Principle

For each significant architectural tool or feature, build a reproducible demonstration: establish a baseline, reproduce the problem (using clearly documented synthetic load or failures if necessary), introduce the change, and compare measurable results and tradeoffs. Examples include load balancing, caching, queues, and rate limiting.
