package com.banana.appointment.bls.util;

import org.springframework.boot.ApplicationArguments;

import java.util.List;

public class AppointmentConfigFactory {

    public static AppointmentVO create(String locationName, String visaType, String visaSubType, String category) {
        AppointmentVO appointment = new AppointmentVO();

        appointment.setLocation(Location.fromName(locationName));
        appointment.setVisaType(VisaType.fromName(visaType));
        appointment.setVisaSubType(VisaSubType.fromName(visaSubType));
        appointment.setCategory(Category.fromName(category));

        return appointment;
    }

    public static AppointmentVO create(ApplicationArguments args) {
        String location = getArgument(args, "location", "Rostov-on-Don");
        String visaType = getArgument(args, "visa-type", "Schengen");
        String visaSubType = getArgument(args, "visa-subtype", "Tourism");
        String category = getArgument(args, "category", "Normal");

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
