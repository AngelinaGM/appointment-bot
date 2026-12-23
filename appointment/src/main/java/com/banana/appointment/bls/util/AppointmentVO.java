package com.banana.appointment.bls.util;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppointmentVO {
    private Location location;
    private VisaType visaType;
    private VisaSubType visaSubType;
    private Category category;
}
