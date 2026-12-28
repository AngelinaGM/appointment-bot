package com.banana.appointment;

import com.banana.appointment.bls.util.AppointmentConfigFactory;
import com.banana.appointment.bls.util.AppointmentVO;
import com.banana.appointment.exception.TooManyRequestsException;
import com.banana.appointment.process.AppointmentProcess;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Objects;

@SpringBootApplication
@RequiredArgsConstructor
@ConfigurationPropertiesScan
@Slf4j
public class AppointmentApplication implements ApplicationRunner {

	private final AppointmentProcess appointmentProcess;
	private final ConfigurableApplicationContext context;


	public static void main(String[] args) {
		SpringApplication.run(AppointmentApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) {
		int maxAttempts = Integer.parseInt(args.getOptionValues("max-attempts") != null ?
				Objects.requireNonNull(args.getOptionValues("max-attempts")).get(0) : "3");

		AppointmentVO appointmentVO = AppointmentConfigFactory.create(args);
        try {
            appointmentProcess.runProcess(appointmentVO, maxAttempts);
        } catch (TooManyRequestsException e) {
			log.error("Too many requests error. Stopping application.", e);
			int exitCode = SpringApplication.exit(context, () -> 1);
			System.exit(exitCode);
        } catch (Exception e) {
			log.error("Critical error. Stopping application.", e);
			System.exit(1);
		}
	}
}
