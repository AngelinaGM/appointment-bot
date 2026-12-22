package com.banana.appointment.process;

import com.banana.appointment.bls.service.AppointmentService;
import com.banana.appointment.bls.service.AuthenticationService;
import com.banana.appointment.browser.BrowserManager;
import com.banana.appointment.exception.AuthenticationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AppointmentProcess {

    private final BrowserManager browserManager;
    private final AuthenticationService authenticationService;
    private final AppointmentService appointmentService;

    public AppointmentProcess(BrowserManager browserManager,
                              AuthenticationService authenticationService,
                              AppointmentService appointmentService) {
        this.browserManager = browserManager;
        this.authenticationService = authenticationService;
        this.appointmentService = appointmentService;
    }

    public void runProcess() {
        browserManager.startOpenedChrome();
        try {
            authenticationService.authenticate(true);

//            appointmentService.bookAppointment();
        } catch (AuthenticationException e) {
            log.error(e.getMessage());
//            browserManager.close();
        }

//      if the chrome doesn't open
//        browserManager.start();
//        authenticationService.authenticate(false);

//        browserManager.close();
    }
}
