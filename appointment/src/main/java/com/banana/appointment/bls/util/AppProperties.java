package com.banana.appointment.bls.util;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app")
@Getter @Setter
public class AppProperties {

    private Urls urls;
    private User user;
    private double captchaTimeout;

    @Getter
    @Setter
    public static class Urls {
        private String base;
        private String login;
        private String appointment;
    }

    @Getter
    @Setter
    public static class User {
        private String email;
        private String password;
    }
}