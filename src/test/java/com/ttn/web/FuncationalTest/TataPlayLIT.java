package com.ttn.web.FuncationalTest;

import java.time.Duration;

import org.openqa.selenium.*;

import org.openqa.selenium.support.ui.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.pageObjects.ProfileFormFillerGivenLocators;
import com.argenx.WebAutomation.seleniumUtils.ConsoleLogUtils;
import com.argenx.WebAutomation.seleniumUtils.OtpHelper;
import com.argenx.WebAutomation.seleniumUtils.SeleniumHelper;

public class TataPlayLIT extends BaseLib {
	private static final Logger LOG = LoggerFactory.getLogger(TataPlayLIT.class);

	@Test
	public void testone() throws Exception {

		WebDriver driver = BaseLib.getActiveDriver();
		SeleniumHelper helper = new SeleniumHelper(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		LOG.info("Test started ");

		// 🔹 Step 1: Conditional Confirm click
		By confirmBtnLocator = By.xpath("//span[normalize-space(text())='Confirm']");
		try {
			WebElement confirmBtn = wait.withTimeout(Duration.ofSeconds(30))
					.until(ExpectedConditions.visibilityOfElementLocated(confirmBtnLocator));

			if (confirmBtn.isDisplayed()) {
				confirmBtn.click(); // normal click
				System.out.println(" 'Confirm' button found and clicked.");
			}

		} catch (TimeoutException e) {
			System.out.println(" 'Confirm' button not found within 30 seconds — skipping this step.");
		}

		// 🔹 Step 2: Click on Login (main page)
		By loginBtnLocator = By.xpath("//button/following-sibling::button[normalize-space()='Login']");
		WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginBtnLocator));
		loginBtn.click(); // normal Selenium click
		System.out.println(" Clicked on Login button.");

		// 🔹 Step 3: Enter phone number using JavaScript
		// 2️⃣ Wait for phone input and enter number
		By phoneFieldLocator = By.xpath("//input[@placeholder='Enter mobile number']");
		WebElement phoneField = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneFieldLocator));
		helper.enterData("PhoneNumber", phoneField, "7388651695");

		// 🔹 Step 4: Click on Login to trigger OTP
		By otpLoginBtnLocator = By.xpath("//div[normalize-space()='Login']");
		WebElement otpLoginBtn = wait.until(ExpectedConditions.elementToBeClickable(otpLoginBtnLocator));
		otpLoginBtn.click(); // Selenium click
		System.out.println(" Clicked Login to trigger OTP.");

		// 🔹 Step 5: Wait for OTP boxes
		By otpInputsLocator = By.cssSelector(".otp-input-content .otp-container input.otp-input");
		wait.until(ExpectedConditions.visibilityOfElementLocated(otpInputsLocator));

		// 🔹 Step 6: Enter OTP (handled internally)
		new OtpHelper(driver, 10).enterOtp("134679");
		System.out.println(" OTP entered successfully.");

		driver.findElement(By.xpath("//div[normalize-space(text())='Login']")).click();
		
		// after performing the action that should emit the console log:
		// wait for any event
		var any1 = ConsoleLogUtils.waitForTrackingEventValue(driver, Duration.ofSeconds(3), Duration.ofMillis(250),
				null);
		any1.ifPresent(v -> System.out.println("Event seen: " + v));

		// wait for a specific event
		var expected1 = ConsoleLogUtils.waitForTrackingEventValue(driver, Duration.ofSeconds(12),
				Duration.ofMillis(250), "VIEW-PROFILE");
		if (expected1.isPresent()) {
			System.out.println("Got expected event: " + expected1.get());
		} else {
			System.out.println("Not there ");

			//Assert.fail("Expected event not found in time.");
		}

		//driver.findElement(By.xpath("//div[normalize-space(text())='D']")).click();



		// div[@class='profile-card-avatar add-inline']/img
		// better locator (class order-safe)
		By avatarAddImg = By
				.xpath("//div[contains(@class,'profile-card-avatar') and contains(@class,'add-inline')]/img");

		try {
			// present + visible
			WebElement img = wait.until(ExpectedConditions.presenceOfElementLocated(avatarAddImg));
			wait.until(ExpectedConditions.visibilityOf(img));

			
			
			js.executeScript("arguments[0].click();", img);
			// clickable + click
		
			img.click();
			System.out.println(" Avatar add image clicked.");

		} catch (ElementClickInterceptedException | StaleElementReferenceException e) {
			// re-locate and JS-click fallback
			WebElement img = wait.until(ExpectedConditions.presenceOfElementLocated(avatarAddImg));
			js.executeScript("arguments[0].click();", img);
			System.out.println("ℹ️ Fallback JS click used on avatar add image.");
		}

		new ProfileFormFillerGivenLocators(driver, 30).fill(
			    "Akhil QA",
			    "akhil@example.com",
			    "25-35",                 // age
			    "Male",                  // gender
			    java.util.Arrays.asList("Action", "Animation")
			);

		
		
		
		
		// after performing the action that should emit the console log:
				// wait for any event
				var any2 = ConsoleLogUtils.waitForTrackingEventValue(driver, Duration.ofSeconds(12), Duration.ofMillis(250),
						null);
				any2.ifPresent(v -> System.out.println("Event seen: " + v));

				// wait for a specific event
				var expected2 = ConsoleLogUtils.waitForTrackingEventValue(driver, Duration.ofSeconds(12),
						Duration.ofMillis(250), "ADD-PROFILE");
				if (expected2.isPresent()) {
					System.out.println("Got expected event: " + expected2.get());
				} else {
					System.out.println();

					Assert.fail("Expected event not found in time.");
				}
		
		
		

		Thread.sleep(200000);

	}

}
