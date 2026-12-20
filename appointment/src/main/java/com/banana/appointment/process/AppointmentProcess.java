package com.banana.appointment.process;

import com.banana.appointment.bls.service.AuthenticationService;
import com.banana.appointment.browser.BrowserManager;
import org.springframework.stereotype.Component;

@Component
public class AppointmentProcess {

    private final BrowserManager browserManager;
    private final AuthenticationService authenticationService;

    public AppointmentProcess(BrowserManager browserManager, AuthenticationService authenticationService) {
        this.browserManager = browserManager;
        this.authenticationService = authenticationService;
    }

    public void runProcess() {
        browserManager.startOpenedChrome();
        authenticationService.authenticate();
//        browserManager.close();
    }
}
