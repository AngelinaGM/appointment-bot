package com.banana.appointment.bls.pages;

import com.banana.appointment.bls.util.*;
import com.banana.appointment.exception.AppointmentException;
import com.banana.appointment.exception.NoAvailableSlotException;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class AppointmentPage {

    public static final String VISATYPE_FORM = "//form[@id='VisaTypeForm']";
    public static final String DROPDOWN_PARENT = "//span[@role='listbox']/parent::div";
    public static final String FIRST_ITEM_IN_OPTIONS = "//div[@class='k-list-scroller']/ul/li[1]";
    public static final String SUBMIT_BTN = "//button[@id='btnSubmit']";
    public static final String NO_SLOTS_ALERT = "//div[contains(@class, 'alert-danger')]";
// try again btn //a[@href="/Global/appointment/newappointment"][contains(@class,'btn')]


    private final Page page;

    public AppointmentPage(Page page) {
        this.page = page;
    }

    public void isPageOpened() throws AppointmentException {
        if (page.locator(VISATYPE_FORM).isVisible()) {
            log.info("Appointment page is opened");
            log.info(page.url());
            return;
        }
        throw new AppointmentException("Appointment page isn't opened");
    }

    public void fillForm(AppointmentVO appointmentVO) {
        List<Locator> locators = page.locator(DROPDOWN_PARENT).all();
        locators.forEach( l -> {
            String label = l.locator("xpath=./label").textContent();
            if (l.isVisible()) {
                log.info(label);
                switch (label.substring(0, label.length()-1).toLowerCase()) {
                    case "location":
                        selectItemInDropdownList(l, appointmentVO.getLocation().getIndex());
                        break;
                    case "visa type":
                        selectItemInDropdownList(l, appointmentVO.getVisaType().getIndex());
                        break;
                    case "visa sub type":
                        selectItemInDropdownList(l, appointmentVO.getVisaSubType().getIndex());
                        break;
                    case "category":
                        selectItemInDropdownList(l, appointmentVO.getCategory().getIndex());
                        break;
                }
            }
        });
    }

    public String submitForm() throws AppointmentException {
        Response response = page.waitForResponse(
                r -> (r.url().contains("/SlotSelection") || r.url().contains("/Appointment/AppointmentCaptcha?data")),
                () -> page.locator(SUBMIT_BTN).click());
        log.info("Response URL: {}", response.url());
        log.info("HTTP status: {}", response.status());

        String redirectUrl = response.headerValue("location");
        log.info("HTTP redirect url: {}", redirectUrl);
        if (response.status() == 302) {
            return redirectUrl;
        }
        return response.url();
    }

    public void noSlotsAlertCheck(String url) throws NoAvailableSlotException {
        if (url.toLowerCase().contains("/newappointment?msg=")) {
            page.locator(NO_SLOTS_ALERT).waitFor();
            String alertText = page.locator(NO_SLOTS_ALERT).textContent();
            throw new NoAvailableSlotException(alertText.trim());
        }
    }

    private void selectItemInDropdownList(Locator parent, int num) {
        parent.locator("xpath=./span[@role='listbox']").click();
        // find all options with honeypots and find needed one
        List<Locator> items = page.locator(FIRST_ITEM_IN_OPTIONS).all();
        items.forEach( item -> {
            if (item.isVisible()) {
                Locator locationInput = item.locator("xpath=/parent::ul/li[" + num + "]");
                log.info(locationInput.textContent());
                locationInput.click();
            }
        });
    }
}
