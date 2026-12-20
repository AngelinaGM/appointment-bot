package com.banana.appointment.bls.service;

import com.banana.appointment.bls.pages.LoginPage;
import com.banana.appointment.bls.util.AppProperties;
import com.banana.appointment.browser.BrowserManager;
import com.microsoft.playwright.Page;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final BrowserManager browserManager;
    private final AppProperties properties;

    public AuthenticationService(BrowserManager browserManager, AppProperties properties)
    {
        this.browserManager = browserManager;
        this.properties = properties;
    }

    public void authenticate() {
        Page page = browserManager.getPage();

        LoginPage loginPage = new LoginPage(page);

        loginPage.open(properties.getUrls().getLogin());
        // loginPage.enterEmail(email);
        // loginPage.enterPassword(password);
        //
        // Ожидание ручного прохождения CAPTCHA
        //loginPage.waitForSuccessfulLogin();
    }


}
