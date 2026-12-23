package com.banana.appointment.bls.util;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum VisaType {
    NATIONAl("National", 1),
    SCHENGEN("Schengen", 2);

    private final String name;
    private final int index;

    public static VisaType fromName(String name) {
        return Arrays.stream(values())
                .filter(type ->
                        type.getName().equalsIgnoreCase(name.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unknown visa type: " + name
                        ));
    }
}
