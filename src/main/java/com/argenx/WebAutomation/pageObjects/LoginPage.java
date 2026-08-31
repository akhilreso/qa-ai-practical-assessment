package com.argenx.WebAutomation.pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.seleniumUtils.SeleniumHelper;
import com.argenx.WebAutomation.utillib.GetPropertyValues;

import java.time.Duration;

public class LoginPage {

	private WebDriver driver;
	private JavascriptExecutor js;
	private WebDriverWait wait;

	public LoginPage(WebDriver driver) {
		this.driver = driver;

		this.wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "input.form-control[placeholder='Username']")
	private WebElement usernameInput;

	@FindBy(css = "input.form-control[placeholder='Password']")
	private WebElement passwordInput;

	@FindBy(css = "button.btn.btn-lg.btn-primary.btn-block")
	private WebElement loginBtn;

	// Actions
	public void enterUsername(String username) {
		js = (JavascriptExecutor) driver;
		waitUntilVisibleAndScrollable(usernameInput);
		// Force focus
		js.executeScript("arguments[0].focus();", usernameInput);
		usernameInput.click(); // triggers focus on mobile
		usernameInput.clear();
		try {
			usernameInput.sendKeys(username);
		} catch (Exception e) {
			js.executeScript("arguments[0].value = arguments[1];", usernameInput, username);
		}

	}

	public void enterPassword(String password) {

		js = (JavascriptExecutor) driver;
		waitUntilVisibleAndScrollable(passwordInput);

		try {

			if (BaseLib.deviceName.contains("chrome") || BaseLib.deviceName.contains("safari")
					|| BaseLib.deviceName.contains("firefox")) {

				// Force focus
				js.executeScript("arguments[0].focus();", passwordInput);

				passwordInput.click();
				passwordInput.clear();
				System.out.println("using non js way to login for desktop");
				passwordInput.sendKeys(password);

			} else {
				// Force focus
				js.executeScript("arguments[0].focus();", passwordInput); // Focus on the input field
				passwordInput.click();
				passwordInput.clear();
				js.executeScript("arguments[0].value = arguments[1];", passwordInput, password); // Set the new value

			}

		} catch (Exception e) {
			// Fallback using JS
			passwordInput.sendKeys(password);

		}
	}

	public void clickLoginButton() {
		js = (JavascriptExecutor) driver;
		// waitUntilVisibleAndScrollable(loginBtn);
		try {
			loginBtn.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", loginBtn);
		}

	}

	private void waitUntilVisibleAndScrollable(WebElement element) {
		js = (JavascriptExecutor) driver;
		wait.until(ExpectedConditions.visibilityOf(element));
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	// updated code
	public void login(WebDriver driver) {
		SeleniumHelper slhealper = new SeleniumHelper(driver);
		slhealper.waitForPageToBeReady(driver);
		enterUsername(GetPropertyValues.getEnvironmentProperty("username"));
		enterPassword(GetPropertyValues.getEnvironmentProperty("password"));
		clickLoginButton();
		// Wait until the page is fully loaded
		slhealper.waitForPageToBeReady(driver);
		// Then stay on the page for 5 seconds
		try {
			Thread.sleep(9000); // 5000 milliseconds = 5 seconds
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt(); // Restore the interrupted status
			e.printStackTrace();
		}

	}
}
