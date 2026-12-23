package com.banana.appointment.bls.util;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum Category {
    NORMAL("Normal", 1),
    PRIME_TIME("Prime Time", 2);

    private final String name;
    private final int index;

    public static Category fromName(String name) {
        return Arrays.stream(values())
                .filter(category ->
                        category.getName().equalsIgnoreCase(name.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unknown category: " + name
                        ));
    }
}
