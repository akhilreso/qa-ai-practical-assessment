/**
 * 
 */
package com.argenx.WebAutomation.seleniumUtils;

import java.time.Duration;

/**
 * 
 */
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class OtpHelper {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public OtpHelper(WebDriver driver, long timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    /** Fill the OTP into inputs like: .otp-container > input.otp-input (maxlength=1) */
    public void enterOtp(String otp) {
        // 1) Wait for the OTP container to be visible
        By otpInputs = By.cssSelector(".otp-input-content .otp-container input.otp-input");
        wait.until(ExpectedConditions.visibilityOfElementLocated(otpInputs));

        // 2) Grab all the boxes
        java.util.List<WebElement> boxes = driver.findElements(otpInputs);
        if (boxes.isEmpty()) {
            throw new NoSuchElementException("No OTP inputs found with selector: " + otpInputs);
        }

        // 3) Trim/pad OTP to the number of boxes
        int n = Math.min(otp.length(), boxes.size());
        if (n < boxes.size()) {
            // Optional: clear remaining boxes in case they have stale values
            for (WebElement box : boxes) safeClear(box);
        }

        // 4) Type each digit into each box
        for (int i = 0; i < n; i++) {
            WebElement box = boxes.get(i);
            wait.until(ExpectedConditions.elementToBeClickable(box));
            box.click();
            safeClear(box);
            box.sendKeys(String.valueOf(otp.charAt(i)));
            // Many libraries auto-advance to the next input automatically
        }
    }

    private void safeClear(WebElement el) {
        try {
            // clear() sometimes no-ops on masked inputs; force-select + delete as fallback
            el.clear();
            el.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        } catch (Exception ignored) {}
    }
}

