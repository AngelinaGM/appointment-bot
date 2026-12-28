package com.banana.appointment.bls.service;

import com.banana.appointment.autocaptcha.dto.AutocaptchaResponse;
import com.banana.appointment.autocaptcha.service.AutocaptchaService;
import com.banana.appointment.bls.pages.AppointmentPage;
import com.banana.appointment.bls.pages.CaptchaPage;
import com.banana.appointment.bls.pages.HomePage;
import com.banana.appointment.bls.util.AppProperties;
import com.banana.appointment.bls.util.AppointmentVO;
import com.banana.appointment.browser.BrowserManager;
import com.banana.appointment.exception.AppointmentException;
import com.banana.appointment.exception.AuthenticationException;
import com.banana.appointment.exception.TooManyRequestsException;
import com.microsoft.playwright.Response;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private final BrowserManager browserManager;
    private final AppProperties properties;
    private final AutocaptchaService autocaptchaService;

    public AppointmentService(BrowserManager browserManager, AppProperties properties, AutocaptchaService service) {
        this.browserManager = browserManager;
        this.properties = properties;
        this.autocaptchaService = service;
    }

    public void bookAppointment(AppointmentVO appointmentVO) throws AppointmentException, AuthenticationException, TooManyRequestsException {
        HomePage homePage = new HomePage(browserManager.getPage());
        if (!homePage.goToBookForm()) {
            CaptchaPage captchaPage = new CaptchaPage(browserManager.getPage());
            AutocaptchaResponse response = autocaptchaService.postAnalyze(captchaPage.getCaptchaData());
            captchaPage.processCaptcha(response);
            captchaPage.submitCaptcha("/appointment/appointmentcaptcha");
        }

        Response response = browserManager.getLast429Response();
        if (response != null) {
            throw new TooManyRequestsException("HTTP 429 received for URL: " + response.url());
        }

        AppointmentPage appointmentPage = new AppointmentPage(browserManager.getPage());
        appointmentPage.isPageOpened();
        appointmentPage.fillForm(appointmentVO);
        String url = appointmentPage.submitForm();

        if (url.contains("/Appointment/AppointmentCaptcha?data")) {
            // captcha page is opened
            CaptchaPage captchaPage = new CaptchaPage(browserManager.getPage());
            captchaPage.processCaptcha(autocaptchaService.postAnalyze(captchaPage.getCaptchaData()));
            url = captchaPage.submitCaptcha("/SlotSelection");
        }
        // todo: add slot selection step
        // slot selection OR unavailable slots message
        appointmentPage.noSlotsAlertCheck(url);

    }
}
