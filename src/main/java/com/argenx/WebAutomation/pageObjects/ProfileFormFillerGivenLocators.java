package com.argenx.WebAutomation.pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProfileFormFillerGivenLocators {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    public ProfileFormFillerGivenLocators(WebDriver driver, long timeoutSec) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSec));
        this.js = (JavascriptExecutor) driver;
    }

    public void fill(String profileName, String email, String ageValue, String genderValue, List<String> genres) {
        // 1) Name (JS) — //input[@placeholder='Enter profile name']
        WebElement nameInput = waitVisible(By.xpath("//input[@placeholder='Enter profile name']"));
        setValueByJS(nameInput, profileName);

        // 2) Email (JS) — //input[@placeholder='Enter email id']
        if (email != null) {
            WebElement emailInput = waitVisible(By.xpath("//input[@placeholder='Enter email id']"));
            setValueByJS(emailInput, email);
        }

        // 3) Age radio (click) — //input[@value='25-35']/../span/span (value is dynamic)
        if (ageValue != null) {
            By ageClickable = By.xpath("//input[@value='" + ageValue + "']/../span/span");
            clickWithWait(ageClickable);
        }

        // 4) Gender radio (click) — //input[@value='Male']/../span/span (value is dynamic)
        if (genderValue != null) {
            By genderClickable = By.xpath("//input[@value='" + genderValue + "']/../span/span");
            clickWithWait(genderClickable);
        }

        // 5) Genre chips (click) — //button[text()='Action'] (text is dynamic)
        if (genres != null) {
            for (String g : genres) {
                By chip = By.xpath("//button[normalize-space(text())='" + g + "']");
                clickIfPresent(chip, 4);
            }
        }

        // 6) Save button (click) — //button[text()='Save']
        clickWithWait(By.xpath("//button[normalize-space(text())='Save']"));
    }

    // ---- helpers ----
    private WebElement waitVisible(By locator) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        scrollIntoView(el);
        return el;
    }

    private void clickWithWait(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        scrollIntoView(el);
        try {
            el.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            // re-find and JS-click as fallback
            WebElement again = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            js.executeScript("arguments[0].click();", again);
        }
    }

    private void clickIfPresent(By locator, int timeoutSeconds) {
        try {
            WebElement el = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.elementToBeClickable(locator));
            scrollIntoView(el);
            try { el.click(); } catch (Exception ex) { js.executeScript("arguments[0].click();", el); }
        } catch (TimeoutException ignored) { }
    }

    private void setValueByJS(WebElement input, String value) {
        input.sendKeys(value);
    }

    private void scrollIntoView(WebElement el) {
        try {
            js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", el);
        } catch (Exception ignored) {}
    }
}
