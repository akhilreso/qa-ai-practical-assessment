/**
 * 
 */
package com.argenx.WebAutomation.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.argenx.WebAutomation.seleniumUtils.CommonUtility;
import com.argenx.WebAutomation.seleniumUtils.SeleniumHelper;
import com.argenx.WebAutomation.utillib.GetPropertyValues;

/**
 * Page Object for the MG United Home Page
 * 
 * @author Akhilesh Kumar
 */
public class MgUnitedHomePage {

	private WebDriver driver;
	private SeleniumHelper helper;
	private CommonUtility commonUtility;
	protected static Logger logger = LoggerFactory.getLogger(MgUnitedHomePage.class);
	private SoftAssert softAssertHelper;

	public MgUnitedHomePage(SeleniumHelper helper, WebDriver driver) {
		this.driver = driver;
		this.helper = helper;
		this.commonUtility = new CommonUtility(driver);
		PageFactory.initElements(driver, this);
		softAssertHelper = new SoftAssert();
	}

	// Locators for elements on the MG United homepage
	@FindBy(how = How.XPATH, using = "//a")
	private List<WebElement> allLinks;

	@FindBy(how = How.XPATH, using = "//img")
	private List<WebElement> allImages;

	@FindBy(how = How.XPATH, using = "//input[@placeholder='Username']")
	private WebElement usernameNameFiled;

	@FindBy(how = How.XPATH, using = "//input[@placeholder='Password']")
	private WebElement passwordInput;

	@FindBy(how = How.XPATH, using = "//button[@id='loginButton']")
	private WebElement loginButton;

	/**
	 * Validates broken links on the homepage.
	 */
	public void validateBrokenLinks() {
		try {
			logger.info("Validating all broken links on the homepage...");
			String currentURL = helper.getCurrentpageUrl();
			if (currentURL.contains("UAT")) {
				String username = GetPropertyValues.getEnvironmentProperty("username");
				String password = GetPropertyValues.getEnvironmentProperty("password");
				helper.enterData(usernameNameFiled, username);
				helper.enterData(passwordInput, password);
				helper.click("Clicked", loginButton);

				for (WebElement link : allLinks) {
					String url = link.getAttribute("href");
					if (url == null || url.isEmpty()) {
						logger.warn("URL is either null or empty: {}", link.getText());
						continue;
					}
					int statusCode = helper.getHttpResponseStatus(url);
					logger.info("Validating URL: {}, Status Code: {}", url, statusCode);
					Assert.assertTrue(statusCode < 400, "Broken link found: " + url);
				}

			} else {
				for (WebElement link : allLinks) {
					String url = link.getAttribute("href");
					if (url == null || url.isEmpty()) {
						logger.warn("URL is either null or empty: {}", link.getText());
						continue;
					}
					int statusCode = helper.getHttpResponseStatus(url);
					logger.info("Validating URL: {}, Status Code: {}", url, statusCode);
					Assert.assertTrue(statusCode < 400, "Broken link found: " + url);
				}

			}

		} catch (Exception e) {
			logger.error("Error while validating broken links", e);
			Assert.fail("Failed to validate broken links on the homepage");
		}
	}

	/**
	 * Validates broken images on the homepage.
	 */
	public void validateBrokenImages() {
		try {

			String currentURL = helper.getCurrentpageUrl();
			if (currentURL.contains("UAT")) {
				String username = GetPropertyValues.getEnvironmentProperty("username");
				String password = GetPropertyValues.getEnvironmentProperty("password");
				helper.enterData(usernameNameFiled, "argenx-global-user");
				helper.enterData(passwordInput, "Xe8ykPK;#@dW");
				helper.click("Clicked", loginButton);

				logger.info("Validating all broken images on the homepage...");
				for (WebElement image : allImages) {
					String src = image.getAttribute("src");
					if (src == null || src.isEmpty()) {
						logger.warn("Image source is either null or empty: {}", image.getAttribute("alt"));
						continue;
					}
					int statusCode = helper.getHttpResponseStatus(src);
					logger.info("Validating Image SRC: {}, Status Code: {}", src, statusCode);
					Assert.assertTrue(statusCode < 400, "Broken image found: " + src);
				}
			} else {

				logger.info("Validating all broken images on the homepage...");
				for (WebElement image : allImages) {
					String src = image.getAttribute("src");
					if (src == null || src.isEmpty()) {
						logger.warn("Image source is either null or empty: {}", image.getAttribute("alt"));
						continue;
					}
					int statusCode = helper.getHttpResponseStatus(src);
					logger.info("Validating Image SRC: {}, Status Code: {}", src, statusCode);
					Assert.assertTrue(statusCode < 400, "Broken image found: " + src);
				}
			}
		} catch (Exception e) {
			logger.error("Error while validating broken images", e);
			Assert.fail("Failed to validate broken images on the homepage");
		}
	}
}
