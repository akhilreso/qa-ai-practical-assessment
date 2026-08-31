/**
 * 
 */
package com.argenx.WebAutomation.BrowserStackUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class BrowserStackTestCheck {

	public static void main(String[] args) {
		String USERNAME = "akhileshkumar_KFaA4p"; // Replace with your new username
		String ACCESS_KEY = "R5ARf9zVjzKGMHWUCmDp"; // Replace with your new access key

		try {
			// BrowserStack options
			Map<String, Object> bstackOptions = new HashMap<>();
			bstackOptions.put("osVersion", "12.0");
			bstackOptions.put("deviceName", "Samsung Galaxy S24 Ultra");
			bstackOptions.put("realMobile", "true");
			bstackOptions.put("buildName", "Simple Check");
			bstackOptions.put("sessionName", "Test BrowserStack Login");

			DesiredCapabilities caps = new DesiredCapabilities();
			caps.setCapability("browserName", "Chrome");
			caps.setCapability("bstack:options", bstackOptions);

			URL url = new URL("https://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub");
			WebDriver driver = new RemoteWebDriver(url, caps);

			driver.get("https://www.google.com");
			System.out.println("Page Title: " + driver.getTitle());

			driver.quit();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
