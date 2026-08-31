/**
 * 
 */
package com.argenx.WebAutomation.base;

/**
 * 
 */
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestFirefoxDriver {
	public static void main(String[] args) {
		try {
			FirefoxDriver driver = new FirefoxDriver();
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("window-size=1200x800"); // Set window size
			

			driver.get("https://www.google.com"); // Open Google
			System.out.println("Title: " + driver.getTitle());

			driver.quit(); // Quit the driver
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
