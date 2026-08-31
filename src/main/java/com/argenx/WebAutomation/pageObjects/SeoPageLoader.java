package com.argenx.WebAutomation.pageObjects;


import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeoPageLoader {

    private final WebDriver driver;

    public SeoPageLoader(WebDriver driver) {
        this.driver = driver;
    }

    public void load(String url) {
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        // Wait for JS to load main content (tune selector as you like)
        wait.until((ExpectedCondition<Boolean>) wd -> {
            try {
                return wd.findElements(By.cssSelector(".seo-group, .carousel-card, .infinite-scroll-component"))
                        .size() > 0;
            } catch (Exception e) {
                return false;
            }
        });

        // Optional: wait for network idle-ish
        try {
            Thread.sleep(1500);
        } catch (InterruptedException ignored) {}
    }

    public Document getDocument() {
        String html = driver.getPageSource();
        return Jsoup.parse(html);
    }
}
