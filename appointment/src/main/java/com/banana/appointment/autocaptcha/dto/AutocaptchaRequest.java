package com.banana.appointment.autocaptcha.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AutocaptchaRequest {
    private String task;
    private List<ImageData> captcha;

    public record ImageData(
            String id,
            String image
    ) {}
}