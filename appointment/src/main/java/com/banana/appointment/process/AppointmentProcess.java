package com.banana.appointment.process;

import com.banana.appointment.bls.service.AppointmentService;
import com.banana.appointment.bls.service.AuthenticationService;
import com.banana.appointment.bls.util.AppointmentVO;
import com.banana.appointment.browser.BrowserManager;
import com.banana.appointment.exception.AppointmentException;
import com.banana.appointment.exception.AuthenticationException;
import com.banana.appointment.exception.NoAvailableSlotException;
import com.banana.appointment.exception.TooManyRequestsException;
import lombok.SneakyThrows;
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

    @SneakyThrows
    public void runProcess(AppointmentVO appointmentVO, int maxBookAttempts) throws TooManyRequestsException {
        browserManager.startOpenedChrome();
        try {
            authenticationService.authenticate(true);

            for (int attempt = 0; attempt < maxBookAttempts; attempt++) {
                try {
                    appointmentService.bookAppointment(appointmentVO);
                    log.info("Appointment process completed successfully.");
                    return;

                } catch (NoAvailableSlotException e) {
                    if (attempt == maxBookAttempts - 1) {
                        log.error("Maximum number of retries reached.", e);
                        throw new NoAvailableSlotException(e.getMessage());
                    }

                    log.warn("Attempt {} failed. Retrying... ({}/{})",
                            attempt + 1, attempt + 1, maxBookAttempts, e);
                    Thread.sleep(1000);

                } catch (AppointmentException e) {
                    log.error("Appointment process failed. No retry.", e);
                    throw new AppointmentException(e.getMessage());
                }
            }
        } catch (AuthenticationException e) {
            log.error(e.getMessage());
            throw new AuthenticationException(e.getMessage());
        } catch (TooManyRequestsException e) {
            browserManager.logCookies();
            throw new TooManyRequestsException(e.getMessage());
        } catch (NoAvailableSlotException e) {
            browserManager.logCookies();
            log.error(e.getMessage());
            throw new NoAvailableSlotException(e.getMessage());
        } catch (AppointmentException e) {
            browserManager.logCookies();
            log.error(e.getMessage());
            throw new AppointmentException(e.getMessage());
        }
    }
}
