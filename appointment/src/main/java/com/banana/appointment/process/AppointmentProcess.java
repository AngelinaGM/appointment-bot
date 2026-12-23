package com.banana.appointment.process;

import com.banana.appointment.bls.service.AppointmentService;
import com.banana.appointment.bls.service.AuthenticationService;
import com.banana.appointment.bls.util.AppointmentConfigFactory;
import com.banana.appointment.bls.util.AppointmentVO;
import com.banana.appointment.browser.BrowserManager;
import com.banana.appointment.exception.AppoitmentException;
import com.banana.appointment.exception.AuthenticationException;
import com.banana.appointment.exception.NoAvailableSlotException;
import com.banana.appointment.exception.TooManyRedirectsException;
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

    public void runProcess(AppointmentVO appointmentVO, int maxBookAttempts) {
        browserManager.startOpenedChrome();
        try {
            authenticationService.authenticate(true);

            for (int attempt = 0; attempt < maxBookAttempts; attempt++) {
                try {
                    appointmentService.bookAppointment(appointmentVO);
                    log.info("Appointment process completed successfully.");
                    return;

                } catch (NoAvailableSlotException e) {
                    if (attempt == maxBookAttempts) {
                        log.error("Maximum number of retries reached.", e);
                        return;
                    }

                    log.warn("Attempt {} failed. Retrying... ({}/{})",
                            attempt + 1, attempt + 1, maxBookAttempts, e);

                } catch (AppoitmentException e) {
                    log.error("Appointment process failed. No retry.", e);
                    return;
                }
//                catch (TooManyRedirectsException e) {
//                    log.error("Too many redirects error", e);
//                    return;
//                }

            }

        } catch (AuthenticationException e) {
            log.error(e.getMessage());
            browserManager.close();
        } catch (TooManyRedirectsException e) {
            log.error("Too many requests error", e);
            browserManager.close();
        }

//      if the chrome doesn't open
//        browserManager.start();
//        authenticationService.authenticate(false);

//        browserManager.close();
    }
}
