package com.banana.appointment.bls.service;

import com.banana.appointment.autocaptcha.dto.AutocaptchaResponse;
import com.banana.appointment.autocaptcha.service.AutocaptchaService;
import com.banana.appointment.bls.pages.CaptchaPage;
import com.banana.appointment.bls.pages.HomePage;
import com.banana.appointment.bls.pages.LoginPage;
import com.banana.appointment.bls.util.AppProperties;
import com.banana.appointment.browser.BrowserManager;
import com.banana.appointment.exception.AuthenticationException;
import com.banana.appointment.exception.TooManyRequestsException;
import com.microsoft.playwright.Page;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final BrowserManager browserManager;
    private final AppProperties properties;
    private final AutocaptchaService autocaptchaService;

    public AuthenticationService(BrowserManager browserManager, AppProperties properties, AutocaptchaService service) {
        this.browserManager = browserManager;
        this.properties = properties;
        this.autocaptchaService = service;
    }

    public void authenticate(boolean chromeIsOpened) throws AuthenticationException, TooManyRequestsException {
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

        CaptchaPage captchaPage = new CaptchaPage(page);
        AutocaptchaResponse response = autocaptchaService.postAnalyze(captchaPage.getCaptchaData());
        captchaPage.processCaptcha(response);
        captchaPage.submitCaptcha("appointment.blsspainrussia.ru");

        HomePage homePage = new HomePage(page);
        homePage.isPageOpened();
    }

}