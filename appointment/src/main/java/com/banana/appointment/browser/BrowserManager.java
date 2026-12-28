package com.banana.appointment.browser;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.Cookie;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@Component
@Slf4j
public class BrowserManager implements AutoCloseable {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    @Getter
    private Page page;

    private final AtomicReference<Response> last429Response =
            new AtomicReference<>();

    public Response getLast429Response() {
        return last429Response.getAndSet(null);
    }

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

//        page.onRequestFailed(request -> {
//            log.error(
//                    "Request failed. URL: {}, failure: {}",
//                    request.url(),
//                    request.failure()
//            );
//        });
    }

    public void initConfiguration() {
        // log url and status code on each response
        context.onResponse(r -> {
            if (r.status() == 429) {
                last429Response.set(r);
                log.error("HTTP 429 received. URL: {}", r.url());
            }
        });
    }

    @Override
    public void close() {
        this.createScreenshot();
        if (page != null) {
            page.close();
            log.info("Page is closed");
        }
        if (context != null) {
            context.close();
            log.info("Context is closed");
        }
        if (browser != null) {
            browser.close();
            log.info("Browser is closed");
        }
    }

    public void logCookies() {
        List<Cookie> cookies = context.cookies();
        cookies.forEach(c -> {
            log.info("{}: {}", c.name, c.value);
        });
    }

    public String createScreenshot() {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

        Path screenshotPath = Paths.get("screenshots", "screenshot_" + timestamp + ".png");
        page.screenshot(new Page.ScreenshotOptions().setPath(screenshotPath).setFullPage(true));
        return screenshotPath.toString();
    }
}
