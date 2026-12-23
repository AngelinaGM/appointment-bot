package com.banana.appointment.bls.util;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum Location {
    MOSCOW("Moscow", 1),
    NOVOSIBIRSK( "Novosibirsk", 2),
    SAMARA("Samara", 3),
    NIZHNY_NOVGOROD("Nizhny Novgorod",4),
    ROSTOV_ON_DON("Rostov-on-Don", 5),
    YEKATERINBURG("", 6),
    KAZAN("", 7),
    ST_PETERSBURG("", 8);

    private final String name;
    private final int index;

    public static Location fromName(String name) {
        return Arrays.stream(values())
                .filter(location ->
                        location.getName().equalsIgnoreCase(name.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unknown location: " + name
                        ));
    }
}
