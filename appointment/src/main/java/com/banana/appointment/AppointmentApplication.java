package com.banana.appointment;

import com.banana.appointment.process.AppointmentProcess;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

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
		appointmentProcess.runProcess();
	}
}
