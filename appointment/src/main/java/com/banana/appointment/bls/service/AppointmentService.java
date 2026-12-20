package com.banana.appointment.bls.service;

import com.banana.appointment.browser.BrowserManager;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private final BrowserManager browserManager;

    public AppointmentService(BrowserManager browserManager) {
        this.browserManager = browserManager;
    }
}
