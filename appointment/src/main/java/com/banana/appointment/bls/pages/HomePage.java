package com.banana.appointment.bls.pages;

import com.banana.appointment.exception.AuthenticationException;
import com.banana.appointment.exception.TooManyRequestsException;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import lombok.extern.slf4j.Slf4j;

import java.util.*;

@Slf4j
public class HomePage {

    public static final String BOOK_NEW_BTN = "//ul[contains(@class,'navbar-nav')]//a[@href='/Global/appointment/newappointment']";
    public  static final String MAIN_TITLE = "//main//h4";

    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public boolean goToBookForm() throws TooManyRequestsException {
        Response response = page.waitForResponse(
                r -> r.url().contains("/appointment/newappointment"),
                () -> page.locator(BOOK_NEW_BTN).click());
        log.info("Response URL: {}", response.url());
        log.info("HTTP status: {}", response.status());
        String redirectUrl = response.headerValue("location");
        log.info("HTTP redirect url: {}", redirectUrl);
        if (redirectUrl != null && !redirectUrl.toLowerCase().contains("appointment/visatype")) {
            return false;
        }
        if (response.status() == 429) {
            throw new TooManyRequestsException("Too many requests: " + response.status());
        }
        return true;
    }

    private void waitForCaptchaCompletion(double timeout) {
//        captcha();
        log.info("========================================\n" +
                "ACTION REQUIRED\n" +
                "\n" +
                "Please solve the APPOINTMENT CAPTCHA in the browser.\n" +
                "\n" +
                "Waiting for completion...\n" +
                "========================================");

        page.waitForURL(
                url -> url.toLowerCase().contains("/appointment/visatype"),
                new Page.WaitForURLOptions().setTimeout(timeout)
        );
    }

    public void isPageOpened() throws AuthenticationException {
        if (page.locator(MAIN_TITLE).isVisible()) {
            log.info("Account home page is opened");
            log.info(page.url());
        } else {
            throw new AuthenticationException("Account home page isn't opened");
        }
    }
}
