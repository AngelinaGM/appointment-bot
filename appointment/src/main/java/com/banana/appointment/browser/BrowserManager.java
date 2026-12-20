package com.banana.appointment.browser;

import com.microsoft.playwright.*;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BrowserManager implements AutoCloseable {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    @Getter
    private Page page;

    public void start() {
        this.playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
    }

    public void startOpenedChrome() {
        playwright = Playwright.create();
        browser = playwright.chromium().connectOverCDP("http://localhost:9222");
        context = browser.contexts().get(0);
        page = context.pages().get(0);
        log.info(page.url());
    }

    @Override
    public void close() throws Exception {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (page != null) page.close();
    }
}
