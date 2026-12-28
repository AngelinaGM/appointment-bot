package com.banana.appointment.autocaptcha.service;

import com.banana.appointment.autocaptcha.client.AutocaptchaClient;
import com.banana.appointment.autocaptcha.dto.AutocaptchaRequest;
import com.banana.appointment.autocaptcha.dto.AutocaptchaResponse;
import org.springframework.stereotype.Service;

@Service
public class AutocaptchaService {
    private final AutocaptchaClient client;

    public AutocaptchaService(AutocaptchaClient client) {
        this.client = client;
    }

    public AutocaptchaResponse postAnalyze(AutocaptchaRequest request) {
        return client.analyze(request);
    }
}
