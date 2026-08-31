package com.argenx.WebAutomation.BrowserStackUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Akhilesh
 * @apiNote Utility class for configuring and managing devices on BrowserStack
 *          for both iOS and Android devices.
 */
public class BrowserStackDeviceConfigs {

	private static final String USERNAME = "akhileshkumar_KFaA4p"; // BrowserStack Username
	private static final String ACCESS_KEY = "R5ARf9zVjzKGMHWUCmDp"; // BrowserStack Access Key

	/**
	 * @author Akhilesh Kumar
	 * @implNote Configure and return a WebDriver for a specific mobile device.
	 *
	 * @param os          Operating system (e.g., "iOS", "Android")
	 * @param osVersion   OS version (e.g., "16.0", "12.0")
	 * @param deviceName  Mobile device name (e.g., "iPhone 14 Pro", "Google Pixel
	 *                    6")
	 * 
	 * @param browserName Browser name (e.g., "Safari", "Chrome")
	 * @param buildName   Build name for BrowserStack
	 * @param sessionName Test session name for BrowserStack
	 * @return Configured WebDriver
	 * @throws MalformedURLException If the BrowserStack hub URL is incorrect
	 */
	public synchronized WebDriver configureDevice(String os, String osVersion, String deviceName, String browserName,
			String buildName, String sessionName) throws MalformedURLException {
		// BrowserStack options
		Map<String, Object> browserstackOptions = new HashMap<>();
		browserstackOptions.put("os", os); // Operating System
		browserstackOptions.put("osVersion", osVersion); // OS Version
		browserstackOptions.put("deviceName", deviceName); // Device Name
		browserstackOptions.put("realMobile", "true"); // Use real mobile devices
		browserstackOptions.put("buildName", buildName); // Build name for tracking
		browserstackOptions.put("sessionName", sessionName); // Session name

		browserstackOptions.put("debug", "true"); // Enable debugging
		browserstackOptions.put("networkLogs", "true"); // Enable network logs

		// Desired Capabilities
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("browserName", browserName); // Browser name (Safari/Chrome)
		caps.setCapability("bstack:options", browserstackOptions); // Add BrowserStack-specific options

		// BrowserStack Hub URL
		URL hubURL = new URL("https://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub");

		return new RemoteWebDriver(hubURL, caps);
	}

	// ---------------- Desktop Browsers ---------------- //

	public synchronized WebDriver configDesktopChrome(String sessionName) throws MalformedURLException {
		return configureDesktop("Windows", "10", "chrome", "Percy_Run_For_All_Devises", sessionName);
	}

	public synchronized WebDriver configDesktopFirefox(String sessionName) throws MalformedURLException {
		return configureDesktop("Windows", "10", "firefox", "Percy_Run_For_All_Devises", sessionName);
	}

	public synchronized WebDriver configDesktopEdge(String sessionName) throws MalformedURLException {
		return configureDesktop("Windows", "10", "edge", "Percy_Run_For_All_Devises", sessionName);
	}

	public synchronized WebDriver configMacSafari(String sessionName) throws MalformedURLException {
		return configureDesktop("OS X", "Monterey", "safari", "Percy_Run_For_All_Devises", sessionName);
	}

	/**
	 * Configure and return a WebDriver for a desktop browser on BrowserStack.
	 * 
	 * @author Akhilesh Kumar
	 * @param os          OS Name (e.g., "Windows", "OS X")
	 * @param osVersion   OS Version (e.g., "10", "Monterey")
	 * @param browserName Browser Name (e.g., "chrome", "firefox")
	 * @param buildName   Build name
	 * @param sessionName Session name
	 * @return WebDriver instance
	 * @throws MalformedURLException If URL is malformed
	 */
	public synchronized WebDriver configureDesktop(String os, String osVersion, String browserName, String buildName,
			String sessionName) throws MalformedURLException {

		Map<String, Object> browserstackOptions = new HashMap<>();
		browserstackOptions.put("os", os);
		browserstackOptions.put("osVersion", osVersion);
		browserstackOptions.put("buildName", buildName);
		browserstackOptions.put("sessionName", sessionName);
		browserstackOptions.put("debug", "true");
		browserstackOptions.put("networkLogs", "true");

		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("browserName", browserName);
		caps.setCapability("bstack:options", browserstackOptions);

		URL hubURL = new URL("https://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub");

		return new RemoteWebDriver(hubURL, caps);
	}

	// ---------------- iOS Devices ---------------- //

	public synchronized WebDriver configiPhone13(String sessionName) throws MalformedURLException {
		return configureDevice("iOS", "16.0", "iPhone 13", "Safari", "Percy_Run_For_All_Devises", sessionName);
	}

	public synchronized WebDriver configiPhone15ProMax(String sessionName) throws MalformedURLException {
		return configureDevice("iOS", "17.4", "iPhone 15 Pro Max", "Safari", "Percy_Run_For_All_Devises", sessionName);
	}

	public synchronized WebDriver configiPhone16(String sessionName) throws MalformedURLException {
		return configureDevice("iOS", "17.4", "iPhone 15 Pro Max", "Safari", "Percy_Run_For_All_Devises", sessionName);
	}

	public synchronized WebDriver configiPad10th(String sessionName) throws MalformedURLException {
		return configureDevice("iOS", "17.4", "iPad Pro 13 2024", "Chrome", "Percy_Run_For_All_Devices", sessionName);
	}

	// ---------------- Android Devices ---------------- //

	public synchronized WebDriver configGalaxyS22Ultra(String sessionName) throws MalformedURLException {
		return configureDevice("Android", "14.0", "Samsung Galaxy S24 Ultra", "Chrome", "Percy_Run_For_All_Devises",
				sessionName);
	}

	public synchronized WebDriver configPixel9ProXL(String sessionName) throws MalformedURLException {
		return configureDevice("Android", "12.0", "Google Pixel 9 Pro XL", "Chrome", "Percy_Run_For_All_Devices",
				sessionName);
	}

	public synchronized WebDriver configAndroidTabletS9(String sessionName) throws MalformedURLException {
		return configureDevice("Android", "13.0", "Samsung Galaxy Tab S9", "Chrome", "Percy_Run_For_All_Devices",
				sessionName);
	}
}
