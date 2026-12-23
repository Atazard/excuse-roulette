package com.atazard.excuse_roulette.integration_tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlaywrightSmokeIT {

    @Test
    void shouldLaunchChromiumHeadless() {

        try (Playwright playwright = Playwright.create();
             Browser browser = playwright.chromium().launch()) {

            Page page = browser.newPage();

            page.setContent(
                    "<html><head><title>Playwright Test</title></head>" +
                            "<body><h1>Hello Playwright</h1></body></html>"
            );

            assertEquals("Playwright Test", page.title());
        }
    }


    @Disabled("This test is here mostly for future reference in needed")
    @Test
    void shouldLaunchChromiumHeaded() {

        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(false) // If we want to see the browser
//                .setSlowMo(1000) // If we want the test to play slower
                ;

        try (Playwright playwright = Playwright.create();
             Browser browser = playwright.chromium().launch(launchOptions)) {

            Page page = browser.newPage();

            page.setContent(
                    "<html><head><title>Playwright Test</title></head>" +
                            "<body><h1>Hello Playwright</h1></body></html>"
            );

            assertEquals("Playwright Test", page.title());
//            page.waitForTimeout(1000); // If we want the page to pause
        }
    }
}
