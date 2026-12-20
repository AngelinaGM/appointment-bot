package com.banana.appointment.bls.pages;

import com.banana.appointment.bls.util.AppProperties;
import com.microsoft.playwright.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;

@Slf4j
public class LoginPage {

    public static final String TITLE_TEXT = "//*[@id='navbarCollapse']//div[contains(@class, 'text-primary')]";
    public static final String EMAIL_INPUT = "//input"; // todo: identify exact locator

    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void open(String url) {
//        page.navigate(url);
        log.info(url);
        String title = page.locator(TITLE_TEXT).textContent();
        log.info(title);
        if (page.locator(TITLE_TEXT).isVisible()) {
            log.info("Login page is opened");
        }
    }

    public void enterEmail(String email) {
        // locate and fill email
    }

    public void submit() {
        // click Verify
    }
}
