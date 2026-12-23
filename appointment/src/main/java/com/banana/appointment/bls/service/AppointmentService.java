package com.banana.appointment.bls.service;

import com.banana.appointment.bls.pages.AppointmentPage;
import com.banana.appointment.bls.pages.HomePage;
import com.banana.appointment.bls.util.AppProperties;
import com.banana.appointment.bls.util.AppointmentVO;
import com.banana.appointment.browser.BrowserManager;
import com.banana.appointment.exception.AppoitmentException;
import com.banana.appointment.exception.AuthenticationException;
import com.banana.appointment.exception.TooManyRedirectsException;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private final BrowserManager browserManager;
    private final AppProperties properties;

    public AppointmentService(BrowserManager browserManager, AppProperties properties) {
        this.browserManager = browserManager;
        this.properties = properties;
    }

    public void bookAppointment(AppointmentVO appointmentVO) throws AppoitmentException, AuthenticationException, TooManyRedirectsException {
        HomePage homePage = new HomePage(browserManager.getPage());
        homePage.isPageOpened();


        homePage.goToBookForm();
        homePage.waitForCaptchaCompletion(properties.getCaptchaTimeout());

        AppointmentPage appointmentPage = new AppointmentPage(browserManager.getPage());
        appointmentPage.isPageOpened();
        appointmentPage.fillForm(appointmentVO);
        appointmentPage.submitForm();

    }
}
