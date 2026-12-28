package com.banana.appointment.autocaptcha.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Configuration
public class AutocaptchaApiConfig {

    @Bean
    public RestClient autocaptchaApiRestClient(
            RestClient.Builder builder,
            @Value("${autocaptcha-api.base-url}") String baseUrl,
            @Value("${autocaptcha-api.api-key}") String apiKey) {

        return builder
                .baseUrl(baseUrl)
                .defaultHeader(
                        HttpHeaders.AUTHORIZATION,
                        "Bearer " + apiKey
                )
                .defaultHeader(
                        HttpHeaders.CONTENT_TYPE,
                        MediaType.APPLICATION_JSON_VALUE
                )
                .build();
    }
}