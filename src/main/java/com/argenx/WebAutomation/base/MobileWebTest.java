package com.argenx.WebAutomation.base;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class MobileWebTest {

    private static final String USERNAME = "akhileshkumar_6NpToB"; // BrowserStack Username
    private static final String ACCESS_KEY = "xxxr65xNz4ShYv31WaBW"; // BrowserStack Access Key

    /**
     * Configure and return a WebDriver for a specific mobile device.
     *
     * @param os          Operating system (e.g., "iOS", "Android")
     * @param osVersion   OS version (e.g., "16.0", "12.0")
     * @param deviceName  Mobile device name (e.g., "iPhone 14 Pro", "Google Pixel 6")
     * @param browserName Browser name (e.g., "Safari", "Chrome")
     * @param buildName   Build name for BrowserStack
     * @param sessionName Test session name for BrowserStack
     * @return Configured WebDriver
     * @throws MalformedURLException If the BrowserStack hub URL is incorrect
     */
    public static WebDriver configureMobileWebDriver(String os, String osVersion, String deviceName, String browserName,
                                                     String buildName, String sessionName) throws MalformedURLException {
        // BrowserStack options
        Map<String, Object> browserstackOptions = new HashMap<>();
        browserstackOptions.put("os", os);                    // Operating System
        browserstackOptions.put("osVersion", osVersion);      // OS Version
        browserstackOptions.put("deviceName", deviceName);    // Device Name
        browserstackOptions.put("realMobile", "true");        // Use real mobile devices
        browserstackOptions.put("buildName", buildName);      // Build name for tracking
        browserstackOptions.put("sessionName", sessionName);  // Session name
        browserstackOptions.put("debug", "true");             // Enable debugging
        browserstackOptions.put("networkLogs", "true");       // Enable network logs

        // Desired Capabilities
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", browserName);       // Browser name (Safari/Chrome)
        caps.setCapability("bstack:options", browserstackOptions); // Add BrowserStack-specific options

        // BrowserStack Hub URL
        URL hubURL = new URL("https://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub");

        return new RemoteWebDriver(hubURL, caps);
    }

    public static void main(String[] args) {
        try {
            // Example: Configure WebDriver for an iPhone 14 Pro with Safari
            WebDriver driver = configureMobileWebDriver(
                    "iOS",                   // OS
                    "16.0",                  // OS Version
                    "iPhone 14 Pro",         // Device Name
                    "Safari",                // Browser Name
                    "Mobile Web Test Build", // Build Name
                    "iPhone Safari Test"     // Session Name
            );

            // Test Actions
            driver.get("https://www.example.com"); // Replace with your app URL
            System.out.println("Page title: " + driver.getTitle());

            // Close the browser
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
