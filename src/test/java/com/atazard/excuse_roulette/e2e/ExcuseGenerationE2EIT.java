package com.atazard.excuse_roulette.e2e;

import com.atazard.excuse_roulette.config.PostgresTestConfig;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import com.atazard.excuse_roulette.excuse.persistence.ExcuseRepository;
import com.atazard.excuse_roulette.samples.ExcuseSamples;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Import(PostgresTestConfig.class)
public class ExcuseGenerationE2EIT {

    @LocalServerPort
    int port;

    @Autowired
    ExcuseRepository excuseRepository;

    @BeforeEach
    void setup() {
        excuseRepository.deleteAll();
        excuseRepository.saveAllAndFlush(ExcuseSamples.getSampleExcuses());
    }

    @AfterEach
    void tearDown() {
        excuseRepository.deleteAll();
    }

    @Test
    void shouldGenerateExcuse() {
        try (Playwright playwright = Playwright.create();
             Browser browser = playwright.chromium().launch();
             BrowserContext browserContext = browser.newContext()) {
            Page page = browserContext.newPage();

            // Open the application
            page.navigate(String.format("http://localhost:%s", port));

            // Select criteria
            page.getByLabel("Category").selectOption(ExcuseCategory.WORK.name());
            page.getByLabel("Severity").selectOption(ExcuseSeverity.MODERATE.name());
            page.getByLabel("Number of excuses").fill("1");

            // Submit form
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Generate Excuse")).click();

            assertThat(page).hasURL(Pattern.compile(".*/generate\\?.*"));
            assertThat(page.locator("#results .excuse")).hasCount(1);
            assertThat(page.locator("#results .excuse p")).not().isEmpty();
            assertThat(page.locator("#category")).hasValue(ExcuseCategory.WORK.name());
            assertThat(page.locator("#severity")).hasValue(ExcuseSeverity.MODERATE.name());
            assertThat(page.locator("#count")).hasValue("1");
        }
    }

    @Test
    void shouldPreventSubmittingInvalidCount() {
        try (Playwright playwright = Playwright.create();
             Browser browser = playwright.chromium().launch();
             BrowserContext browserContext = browser.newContext()) {
            Page page = browserContext.newPage();

            page.navigate(String.format("http://localhost:%s", port));

            // Enter invalid count
            page.getByLabel("Number of excuses").fill("-1");

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Generate Excuse")).click();

            // Verify that the count is invalid because it is below the minimum valid value
            assertEquals(Boolean.TRUE, page.locator("#count").evaluate("(element) => element.validity.rangeUnderflow"));
            assertThat(page).hasURL(String.format("http://localhost:%s/", port));
            assertThat(page.locator("#results .excuse")).hasCount(0);
        }
    }
}
