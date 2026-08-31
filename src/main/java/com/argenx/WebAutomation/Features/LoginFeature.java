/**
 * 
 */
package com.argenx.WebAutomation.Features;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;

/**
 * @author Akhilesh Kumar
 * @since 03/04/2025
 */

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.argenx.WebAutomation.pageObjects.LoginPage;
import com.argenx.WebAutomation.utillib.GetPropertyValues;

public class LoginFeature {

	private LoginPage loginPage;

	public LoginFeature(WebDriver driver) {
		this.loginPage = new LoginPage(driver);
	}



	public synchronized void login(WebDriver driver) {
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> ((JavascriptExecutor) webDriver)
				.executeScript("return document.readyState").equals("complete"));

		loginPage.enterUsername(GetPropertyValues.getEnvironmentProperty("username"));
		loginPage.enterPassword(GetPropertyValues.getEnvironmentProperty("password"));
		loginPage.clickLoginButton();
		// Wait until the page is fully loaded
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> ((JavascriptExecutor) webDriver)
				.executeScript("return document.readyState").equals("complete"));

		// Then stay on the page for 5 seconds
		try {
			Thread.sleep(5000); // 5000 milliseconds = 5 seconds
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt(); // Restore the interrupted status
			e.printStackTrace();
		}

	}

}
