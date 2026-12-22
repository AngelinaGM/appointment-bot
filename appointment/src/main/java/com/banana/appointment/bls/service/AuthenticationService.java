package com.banana.appointment.bls.service;

import com.banana.appointment.bls.pages.LoginPage;
import com.banana.appointment.bls.util.AppProperties;
import com.banana.appointment.browser.BrowserManager;
import com.banana.appointment.exception.AuthenticationException;
import com.microsoft.playwright.Page;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    public static final double CAPTCHA_TIMEOUT = 2_000;    // 60_000 = 1 minute

    private final BrowserManager browserManager;
    private final AppProperties properties;

    public AuthenticationService(BrowserManager browserManager, AppProperties properties) {
        this.browserManager = browserManager;
        this.properties = properties;
    }

    public void authenticate(boolean chromeIsOpened) throws AuthenticationException {
        Page page = browserManager.getPage();

        LoginPage loginPage = new LoginPage(page);

        if (!chromeIsOpened) {
            loginPage.open(properties.getUrls().getLogin());
        } else {
            loginPage.isLoginPageOpened();
        }
        loginPage.enterEmail(properties.getUser().getEmail());
        loginPage.submit();

        loginPage.enterPassword(properties.getUser().getPassword());
        loginPage.waitForCaptchaCompletion(CAPTCHA_TIMEOUT);
    }

}