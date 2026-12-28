package com.banana.appointment.exception;

public class NoAvailableSlotException extends AppointmentException {
    public NoAvailableSlotException(String message) {
        super(message);
    }
}
