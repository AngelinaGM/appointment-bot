package com.banana.appointment.bls.util;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum VisaSubType {
    BUSINESS("Business", 1),
    CULTURAL_ACTIVITIES("", 2),
    DRIVERS_CARRIERS("", 3),
    EU_EEE_FAMILY_MEMBER("", 4),
    PRIVATE_INVITATION("", 5),
    PROPERTY_OWNERS("", 6),
    SAILORS("Sailors", 7),
    STUDIES("", 8),
    TOURISM("Tourism", 9),
    TRANSIT("Transit", 10);

    private final String name;
    private final int index;

    public static VisaSubType fromName(String name) {
        return Arrays.stream(values())
                .filter(subType ->
                        subType.getName().equalsIgnoreCase(name.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unknown visa sub type: " + name
                        ));
    }
}
