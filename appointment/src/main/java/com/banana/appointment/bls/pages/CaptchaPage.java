package com.banana.appointment.bls.pages;

import com.banana.appointment.autocaptcha.dto.AutocaptchaRequest;
import com.banana.appointment.autocaptcha.dto.AutocaptchaResponse;
import com.banana.appointment.exception.TooManyRequestsException;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class CaptchaPage {
    public static final String LOGIN_CAPTCHA_TEXT = "//div[@id='captcha-main-div']//div[contains(@class, 'box-label')]";
    public static final String CAPTCHA_IMG = "//img[@class='captcha-img']/parent::div";
    public static final String CAPTCHA_SS_DIV = "//div[@id='captcha-main-div']/div[contains(@class, 'main-div-container')]";
    public static final String VERIFY_BTN = "//button[@id='btnVerify']";

    private final Page page;

    public CaptchaPage(Page page) {
        this.page = page;
    }

    public AutocaptchaRequest getCaptchaData() {
        List<Locator> tasks = page.locator(LOGIN_CAPTCHA_TEXT).all();
        List<String> colors = new ArrayList<>();
        AtomicReference<String> captchaText = new AtomicReference<>();
        tasks.forEach(t -> {
            String color = (String) t.evaluate("el => getComputedStyle(el).color");
            if (colors.isEmpty()) {
                colors.add(color);
            } else if (!colors.contains(color)) {
                captchaText.set(t.textContent());
            }
        });
        String text = captchaText.get();
        String task = text.substring(text.length()-3);

        List<Locator> images = page.locator(CAPTCHA_IMG).all();
        List<AutocaptchaRequest.ImageData> captcha = new ArrayList<>();

        images.forEach(i -> {
            if (i.isVisible()) {
                String zind = (String) i.evaluate("el => getComputedStyle(el).zIndex");
                Integer ind = Integer.valueOf(zind);
                if (ind > 2000) {
                    captcha.add(new AutocaptchaRequest.ImageData(i.getAttribute("id"),
                            i.locator("img").getAttribute("src")));
                }
            }
        });

        AutocaptchaRequest request = AutocaptchaRequest.builder()
                .task(task)
                .captcha(captcha)
                .build();

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Path screenshotPath = Paths.get("screenshots", "screenshot_captcha_" + timestamp + ".png");
        page.locator(CAPTCHA_SS_DIV).screenshot(new Locator.ScreenshotOptions().setPath(screenshotPath));

        return request;
    }

    public void processCaptcha(AutocaptchaResponse response) {
        // click on id from response
        response.getResults().forEach(img -> {
            String id = img.imageId().length() < 6 ? img.imageId() : img.imageId().substring(0,img.imageId().length()-3);
            String locator = "//div[contains(@id,'" + id + "')]/img[@class='captcha-img']";
            page.locator(locator).click();
        });
    }

    public String submitCaptcha(String url) throws TooManyRequestsException {
        Response response = page.waitForResponse(
                r -> (r.url().toLowerCase().contains(url) || r.url().toLowerCase().contains("/appointment/newappointment")),
                () -> page.locator(VERIFY_BTN).click());
        String redirectUrl = response.headerValue("location");
        if (response.status() == 302) {
            return redirectUrl;
        }
        return response.url();
    }
}
