package com.banana.appointment.autocaptcha.client;

import com.banana.appointment.autocaptcha.dto.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class AutocaptchaClient {

    private final RestClient restClient;

    public AutocaptchaClient(
            @Qualifier("autocaptchaApiRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    public AutocaptchaResponse analyze(AutocaptchaRequest request) {

        return restClient.post()
                .uri("/api/v1/analyze")
                .body(request)
                .retrieve()
                .body(AutocaptchaResponse.class);
    }
}
