package com.banana.appointment;

import com.banana.appointment.bls.util.AppointmentConfigFactory;
import com.banana.appointment.bls.util.AppointmentVO;
import com.banana.appointment.process.AppointmentProcess;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

import java.util.Objects;

@SpringBootApplication
@RequiredArgsConstructor
@ConfigurationPropertiesScan
public class AppointmentApplication implements ApplicationRunner {

	private final AppointmentProcess appointmentProcess;


	public static void main(String[] args) {
		SpringApplication.run(AppointmentApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		int maxAttempts = Integer.parseInt(args.getOptionValues("max-attempts") != null ?
				Objects.requireNonNull(args.getOptionValues("max-attempts")).get(0) : "2");

		AppointmentVO appointmentVO = AppointmentConfigFactory.create(args);
		appointmentProcess.runProcess(appointmentVO, maxAttempts);

//		appointmentProcess.runDevProcess(maxAttempts);
	}
}
