package com.banana.appointment.browser;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.Cookie;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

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

        this.initConfiguration();
    }

    public void startOpenedChrome() {
        playwright = Playwright.create();
        browser = playwright.chromium().connectOverCDP("http://localhost:9222");
        context = browser.contexts().get(0);
        this.initConfiguration();
        page = context.pages().get(0);
        log.info(page.url());

        page.onRequestFailed(request -> {
            log.error(
                    "Request failed. URL: {}, failure: {}",
                    request.url(),
                    request.failure()
            );
        });
    }

    public void initConfiguration() {
        // log url and status code on each response
        context.onResponse(r -> {
//            log.info("Response URL: {}", r.url());
//            log.info("HTTP status: {}", r.status());
        });

        // /Global/newcaptcha/logincaptcha
    }

    @Override
    public void close() {
//        if (page != null) {
//            page.close();
//            log.warn("Page is closed");
//        }
//        if (context != null) {
//            context.close();
//            log.warn("Context is closed");
//        }
//        if (browser != null) {
//            browser.close();
//            log.warn("Page is closed");
//        }
    }

    public void logCookies() {
        List<Cookie> cookies = context.cookies();
        cookies.forEach(c -> {
            log.info("{}: {}", c.name, c.value);
        });
    }
}
