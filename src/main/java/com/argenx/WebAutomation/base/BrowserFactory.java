/*
 * File: BrowserFactory.java
 * Purpose: This file is part of the Selenium automation framework.
 * Author: Akhilesh Kumar
 */

package com.argenx.WebAutomation.base;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v140.emulation.Emulation;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.testng.Reporter;

import com.argenx.WebAutomation.BrowserStackUtils.BrowserStackDeviceConfigs;
import com.epam.healenium.SelfHealingDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BrowserFactory is responsible for managing browser configurations and
 * WebDriver instances. It supports local and remote browser setups,
 * geolocation, and device emulation.
 * 
 * Author: Akhilesh Kumar
 */

public class BrowserFactory {

	protected static Logger logger = LoggerFactory.getLogger(BrowserFactory.class);

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static Map<String, WebDriver> drivers = new HashMap<String, WebDriver>();
	private SelfHealingDriver helingDriver;
	private static RemoteWebDriver remoteDriver;
	private WebDriver driver;

	/*
	 * Normal method for getting browsers
	 */
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public synchronized SelfHealingDriver getHealingBrowser(String browserName, String methodName)
			throws MalformedURLException {
		return helingDriver;

	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @author Akhilesh Kumar
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public synchronized RemoteWebDriver getBrowserRemote(String browserName, String methodName)
			throws MalformedURLException {

		remoteDriver = null;

		String l_browserName = browserName.toLowerCase();
		BrowserStackDeviceConfigs brsConfig = new BrowserStackDeviceConfigs();

		System.out.println(l_browserName + "#################################################");
		switch (l_browserName) {
		case "firefox":
			remoteDriver = (RemoteWebDriver) brsConfig.configDesktopFirefox(methodName);
			break;
		case "edge":
			remoteDriver = (RemoteWebDriver) brsConfig.configDesktopEdge(methodName);
			break;
		case "chrome":
			remoteDriver = (RemoteWebDriver) brsConfig.configDesktopChrome(methodName);
			break;
		case "safari":
			remoteDriver = (RemoteWebDriver) brsConfig.configMacSafari(methodName);
			break;
		case "samsung galaxy s22 ultra":
			remoteDriver = (RemoteWebDriver) brsConfig.configGalaxyS22Ultra(methodName);
			break;
		case "ipad pro 13 2024":
			remoteDriver = (RemoteWebDriver) brsConfig.configiPad10th(methodName);
			break;
		case "iphone 15 pro max":
			System.out.println("###############$$$$$$$$$$$$$$$$$$$$");
			remoteDriver = (RemoteWebDriver) brsConfig.configiPhone15ProMax(methodName);
			break;
		case "samsung galaxy tab s9":
			remoteDriver = (RemoteWebDriver) brsConfig.configAndroidTabletS9(methodName);
			break;

		}
		return remoteDriver;
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @author Akhilesh Kumar
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public synchronized WebDriver getBrowser(String browserName, String methodName) throws MalformedURLException {
		remoteDriver = null;
		String l_browserName = browserName.toLowerCase();
		switch (l_browserName) {
		case "firefox":
			configFirefoxDriverLocal();
			break;
		case "edge":
			configEdgeDriverLocal();
			break;
		case "chrome":
			configChromeDriverLocal();
			break;
		case "safari":
			configSafariDriverLocal();
			break;
		case "f":
			
			break;
		case "samsung galaxy s22 ultra":
		case "ipad pro 13 2024":
		case "iphone 15 pro max":
		case "samsung galaxy tab s9":
			driver = emulateDeviceInChrome(l_browserName);
			break;
		default:
			configChromeDriver();
		}
		return driver;
	}

	/**
	 * Method to launch Chrome in device emulation mode using Chrome DevTools
	 * Protocol.
	 *
	 * @param deviceName The name of the device to simulate.
	 * @return WebDriver instance with device emulation enabled.
	 */
	private WebDriver emulateDeviceInChrome(String deviceName) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		// Apply same optimizations as standard Chrome
		options.setPageLoadStrategy(PageLoadStrategy.EAGER);
		options.addArguments("--remote-allow-origins=*");
		options.addArguments("--no-sandbox");
		options.addArguments("--disable-dev-shm-usage");
		// Headless execution for CI/CD or containerized environments
		if (isHeadlessModeEnabled()) {
			options.addArguments("--headless=new");
			options.addArguments("--disable-gpu"); // Headless mode optimizations
		}
		WebDriver driver = new ChromeDriver(options);
		DevTools devTools = ((ChromeDriver) driver).getDevTools();
		devTools.createSession();

		switch (deviceName) {
		case "samsung galaxy s22 ultra":
			emulateDevice(devTools, 412, 915, 3.5, true);
			break;
		case "ipad pro 13 2024":
			emulateDevice(devTools, 1366, 1024, 2.0, true);
			break;
		case "iphone 15 pro max":
			emulateDevice(devTools, 430, 932, 3.0, true);
			break;
		case "samsung galaxy tab s9":
			emulateDevice(devTools, 800, 1280, 2.0, true);
			break;
		}
		return driver;
	}

	/**
	 * @author Akhilesh Kumar
	 * @since 22/02/2025
	 * @implNote Helper method to configure Chrome DevTools Protocol for device
	 *           emulation.
	 * @see DevTools
	 */
	private void emulateDevice(DevTools devTools, int width, int height, double deviceScaleFactor, boolean isMobile) {
		devTools.send(Emulation.setDeviceMetricsOverride(width, height, deviceScaleFactor, isMobile, Optional.empty(),
				Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(),
				Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
	}

	@SuppressWarnings("deprecation")
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */

	public static WebDriver configChromeDriverForRemote(String browserName, String methodName) {
//		String userName = GetPropertyValues.getGenericProperty("USERNAME");
//		String accessKey = GetPropertyValues.getGenericProperty("ACCESSKEY");
//		String gridURL = GetPropertyValues.getGenericProperty("GRIDURL");

		String username = "akhileshkumar_6NpToB";
		String accessKey = "xxxr65xNz4ShYv31WaBW";

		Map<String, Object> browserstackOptions = new HashMap<>();
		browserstackOptions.put("os", "Windows");
		browserstackOptions.put("osVersion", "10");
		browserstackOptions.put("buildName", "Percy_Run_For_All_Devises");
		browserstackOptions.put("sessionName", methodName);
		browserstackOptions.put("debug", "true"); // Enable visual logs
		browserstackOptions.put("seleniumVersion", "4.27.0");

		
		// Create browser capabilities
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("browserName", "Chrome");
		caps.setCapability("browserVersion", "latest");
		caps.setCapability("bstack:options", browserstackOptions);

		try {
			// URL for BrowserStack Hub
			URL hubURL = new URL("https://" + username + ":" + accessKey + "@hub-cloud.browserstack.com/wd/hub");
			remoteDriver = new RemoteWebDriver(hubURL, caps);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return remoteDriver;
	}

	@SuppressWarnings("deprecation")
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	private WebDriver configFirefoxDriverForRemote(String browserName, String methodName) {
//		String userName = GetPropertyValues.getGenericProperty("USERNAME");
//		String accessKey = GetPropertyValues.getGenericProperty("ACCESSKEY");
//		String gridURL = GetPropertyValues.getGenericProperty("GRIDURL");

		// upload the attachment on BrowserStack

		String username = "akhileshkumar_6NpToB";
		String accessKey = "xxxr65xNz4ShYv31WaBW";

		Map<String, Object> browserstackOptions = new HashMap<>();
		browserstackOptions.put("os", "Windows");
		browserstackOptions.put("osVersion", "10");
		browserstackOptions.put("buildName", "Percy_Run_For_All_Devises");
		browserstackOptions.put("sessionName", methodName);
		browserstackOptions.put("debug", "true"); // Enable visual logs
		browserstackOptions.put("seleniumVersion", "4.27.0");

		// Create browser capabilities
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("browserName", "FireFox");
		caps.setCapability("browserVersion", "latest");
		caps.setCapability("bstack:options", browserstackOptions);

		try {
			// URL for BrowserStack Hub
			URL hubURL = new URL("https://" + username + ":" + accessKey + "@hub-cloud.browserstack.com/wd/hub");
			remoteDriver = new RemoteWebDriver(hubURL, caps);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return remoteDriver;
	}

	/*
	 * Chrome Browser Configuration Method
	 */
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	private void configChromeDriverLocal() throws MalformedURLException {
		if (BaseLib.isBrowserStack.equalsIgnoreCase("false")) {
			ChromeOptions options = new ChromeOptions();
			options.setPageLoadStrategy(PageLoadStrategy.EAGER);
			options.addArguments("--remote-allow-origins=*");
			options.addArguments("window-size=2000x821");
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("enable-geolocation");

			LoggingPreferences logPrefs = new LoggingPreferences();
			logPrefs.enable(LogType.BROWSER, Level.ALL);
			options.setCapability("goog:loggingPrefs", logPrefs);
			// headless mode on selecetion of user
			if (isHeadlessModeEnabled()) {
				options.addArguments("--headless=new");
				options.addArguments("--disable-gpu"); // Headless mode optimizations
			}
			options.addArguments("--no-sandbox"); // Required for Docker
			options.addArguments("--disable-dev-shm-usage"); // Prevent shared memory issues
			try {

				driver = new ChromeDriver(options);
				logger.info("Driver hashcode :  " + driver.hashCode());

			} catch (Exception e) {
				Reporter.log(e.getMessage());
			}
		}
		Reporter.log("Chrome Launched in " + BaseLib.OS, true);
	}



	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void configSafariDriver(String browser) throws MalformedURLException {
		String nodeURL = BaseLib.properties.getProperty("hub_URL");
		SafariOptions safariOptions = new SafariOptions();

		// for headless
		// browserOptions.addArguments("--headless");
		// browserOptions.addArguments("--incognito");

		System.out.println("Safari Browser Initiated");

		driver = (SelfHealingDriver) WebDriverManager.safaridriver().capabilities(safariOptions).remoteAddress(nodeURL)
				.create();

		Reporter.log("Safari Launched in " + BaseLib.OS, true);

	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void configChromeDriver() throws MalformedURLException {

		String nodeURL = BaseLib.properties.getProperty("hub_URL");
		ChromeOptions chromeOptions = new ChromeOptions();

		// for headless
		// chromeOptions.addArguments("--headless");
		// chromeOptions.addArguments("--incognito");

		System.out.println("Chrome Browser Initiated");

		driver = (SelfHealingDriver) WebDriverManager.chromedriver().capabilities(chromeOptions).remoteAddress(nodeURL)
				.create();

		Reporter.log("Chrome Launched in " + BaseLib.OS, true);

	}

	

	/*
	 * Edge Browser Configuration Method
	 */
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	private void configEdgeDriverLocal() {
		System.out.println("#############################edgeDriver######");

		EdgeOptions optionEdge = new EdgeOptions();
		optionEdge.addArguments("window-size=1200x800"); // Set window siz
		if (isHeadlessModeEnabled()) {
			optionEdge.addArguments("--headless=new");
			optionEdge.addArguments("--disable-gpu"); // Headless mode optimizations
		}

		driver = new EdgeDriver(optionEdge);

	}

	
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	private void configSafariDriver() {
		try {
			driver = (SelfHealingDriver) WebDriverManager.safaridriver().create();
		} catch (Exception e) {
			Reporter.log(e.getMessage(), true);
		}
		Reporter.log("Safari Launched in " + BaseLib.OS, true);
	}
	
	
	
	private void configSafariDriverLocal() {
	    SafariOptions safariOptions = new SafariOptions();
	    
	    // Safari does NOT support headless mode officially
	    // and adding arguments like Chrome/Edge won't work.
	    
	    driver = new SafariDriver(safariOptions);
	    
	    // Set window size after initializing
	    driver.manage().window().setSize(new Dimension(1200, 800));
	}
	
	
	private void configFirefoxDriverLocal() {
//	    FirefoxOptions firefoxOptions = new FirefoxOptions();
//	    
//	    // Set window size before starting
//	    firefoxOptions.addArguments("--width=1200");
//	    firefoxOptions.addArguments("--height=800");
//
//	    if (isHeadlessModeEnabled()) {
//	        firefoxOptions.addArguments("--headless");
//	    }
//	    
//	    driver = new FirefoxDriver(firefoxOptions);
	}



	/**
	 * Determines if headless mode should be enabled (can be controlled via
	 * environment variable or config file).
	 */
	private boolean isHeadlessModeEnabled() {
		String headlessEnv = BaseLib.headless;
		return headlessEnv.equalsIgnoreCase("true");
	}

	/*
	 * Method to close All browsers
	 */
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void closeAllDriver() {
		for (String key : drivers.keySet()) {
			drivers.get(key).close();
			drivers.get(key).quit();
		}
	}
}