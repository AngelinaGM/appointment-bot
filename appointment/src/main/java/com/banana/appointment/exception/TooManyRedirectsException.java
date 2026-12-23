package com.banana.appointment.exception;

public class TooManyRedirectsException extends Exception {
    public TooManyRedirectsException(String message) {
        super(message);
    }
}
