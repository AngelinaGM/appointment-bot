package com.banana.appointment.autocaptcha.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AutocaptchaResponse {
    List<ImageResult> results;

    public record ImageResult(
            @JsonProperty("image_id")
            String imageId,

            String description
    ) {}
}