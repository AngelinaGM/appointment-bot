package com.banana.appointment.bls.util;

import org.springframework.boot.ApplicationArguments;

import java.util.List;

public class AppointmentConfigFactory {
    public static final String DEFAULT_LOCATION = "Rostov-on-Don";
    public static final String DEFAULT_VISATYPE = "Schengen";
    public static final String DEFAULT_VISASUBTYPE = "Tourism";
    public static final String DEFAULT_CATEGORY = "Normal";


    public static AppointmentVO create(String locationName, String visaType, String visaSubType, String category) {
        AppointmentVO appointment = new AppointmentVO();

        appointment.setLocation(Location.fromName(locationName));
        appointment.setVisaType(VisaType.fromName(visaType));
        appointment.setVisaSubType(VisaSubType.fromName(visaSubType));
        appointment.setCategory(Category.fromName(category));

        return appointment;
    }

    public static AppointmentVO create(ApplicationArguments args) {
        String location = getArgument(args, "location", DEFAULT_LOCATION);
        String visaType = getArgument(args, "visa-type", DEFAULT_VISATYPE);
        String visaSubType = getArgument(args, "visa-subtype", DEFAULT_VISASUBTYPE);
        String category = getArgument(args, "category", DEFAULT_CATEGORY);

        return create(location, visaType, visaSubType, category);
    }

    private static String getArgument(ApplicationArguments args, String name, String defaultValue) {
        if (args.containsOption(name)) {
            List<String> optionValues = args.getOptionValues(name);
            assert optionValues != null;
            return optionValues.get(0);
        } else {
            return defaultValue;
        }
    }
}
