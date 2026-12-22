package com.banana.appointment.bls.pages;

import com.banana.appointment.exception.AuthenticationException;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class LoginPage {

    public static final String TITLE_TEXT = "//*[@id='navbarCollapse']//div[contains(@class, 'text-primary')]";
    public static final String MODAL_HEADER = "//div[@id='noticeModal']//span";
    public static final String MODAL_OK_BTN = "//div[@id='noticeModal']//button[contains(@class,'btn-success')]";
    public static final String LOGIN_ALERT_ERROR = "//div[@class='alert alert-danger']";
    public static final String EMAIL_INPUT = "//form//input[@type='text']";
    public static final String PERSONAL_DATA_CHECKBOX = "//form//input[@type='checkbox']";
    public static final String VERIFY_BTN = "//button[@id='btnVerify']";
    public static final String EMAIL_TEXT = "//form//b";
    public static final String PASSWORD_DIV = "//div[contains(@class, 'pwd-div')]";
    public static final String PASSWORD_INPUT = "//div[contains(@class, 'pwd-div')]//input[@type='password']";
    public static final String LOGIN_CAPTCHA_TEXT = "//div[contains(@class, 'main-div-container')]//div[contains(@class, 'box-label')]";


    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void open(String url) {
        log.info(url);

        Response response = page.waitForResponse(
                r -> r.url().toLowerCase().contains("/account/login"),
                () -> page.navigate(url));
//        log.info("Response URL: {}", response.url());
        log.info("HTTP status: {}", response.status());
        log.info("HTTP status text: {}", response.statusText());
//        log.info("HTTP status text: {}", response.text() );


//        try {
//            page.navigate(url);
//        } catch (PlaywrightException e) {
//            log.error("Navigation failed: {}", e.getMessage());
//        }

        this.isLoginPageOpened();
    }

    public void isLoginPageOpened() {
        if (page.locator(TITLE_TEXT).isVisible()) {
            log.info("Login page is opened");
        }

        if (page.locator(MODAL_HEADER).isVisible()) {
            log.info("Notice modal window is opened");
            page.locator(MODAL_OK_BTN).click();
        }
    }

    public void enterEmail(String email) {
        List<Locator> inputs = page.locator(EMAIL_INPUT).all();
        inputs.forEach(i -> {
            if (i.isVisible()) {
                i.clear();
                i.fill(email);
                log.info("Email is entered, id=" + i.getAttribute("id"));
            }
        });
    }

    public void enterPassword(String pwd) {
        page.waitForURL(
                url -> url.toLowerCase().contains("/newcaptcha/logincaptcha"),
                new Page.WaitForURLOptions().setTimeout(2_000)
        );

        List<Locator> inputs = page.locator(PASSWORD_INPUT).all();
        inputs.forEach(i -> {
            if (i.isVisible()) {
                i.clear();
                i.fill(pwd);
                log.info("Password is entered, id=" + i.getAttribute("id"));
            }
        });
    }

    public void waitForCaptchaCompletion(double timeout) {
        log.info("========================================\n" +
                "ACTION REQUIRED\n" +
                "\n" +
                "Please solve the LOGIN CAPTCHA in the browser.\n" +
                "\n" +
                "Waiting for completion...\n" +
                "========================================");

        page.waitForURL(
                url -> url.toLowerCase().contains("/home/index"),
                new Page.WaitForURLOptions().setTimeout(timeout)
        );
    }

    public void submit() throws AuthenticationException {
        page.locator(PERSONAL_DATA_CHECKBOX).click();

        Response response = page.waitForResponse(
                r -> r.url().contains("/LoginSubmit"),
                () -> page.locator(VERIFY_BTN).click());
        log.info("Response URL: {}", response.url());
        log.info("HTTP status: {}", response.status());

        String redirectUrl = response.headerValue("location");
        log.info("HTTP redirect url: {}", redirectUrl);

        if (redirectUrl.toLowerCase().contains("/account/login?err=")) {
            page.locator(LOGIN_ALERT_ERROR).waitFor();
            String alertText = page.locator(LOGIN_ALERT_ERROR).textContent();
            throw new AuthenticationException(alertText.trim());
        }
    }
}
