/**
 * 
 */
package com.argenx.WebAutomation.percyUtil;

import java.util.Arrays;
import java.util.Map;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import io.percy.selenium.Percy;

/**
 * @author Akhilesh Kumar
 * @implNote This class manages and captures Percy snapshots for different
 *           screen devices.
 * @since 28/01/2026
 * @see Percy
 */
public class SnapShotUtils {

	/**
	 * Takes a screenshot using Percy with test case grouping and full-page capture
	 * option.
	 *
	 * @param nameOfSnapshot The name of the snapshot.
	 * @param deviceName     The device/browser name.
	 * @param driver         The WebDriver instance.
	 * @param testCaseName   The logical test case name for grouping snapshots in
	 *                       Percy.
	 */
	public synchronized void takeScreenshotByDeviceSize(String nameOfSnapshot, String deviceName, WebDriver driver,
			String testCaseName) {
		Percy percyObject = new Percy(driver);
		String unifiedDeviceName = deviceName.toLowerCase().replaceAll("\\s+", "_");
		String snapshotName = nameOfSnapshot + "_" + unifiedDeviceName;

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Optional: Adjust zoom for layout consistency
		js.executeScript("document.body.style.zoom='1.05'");

		// Take Percy snapshot with test case grouping
		percyObject.screenshot(snapshotName, Map.of("fullPage", true, "testCase", testCaseName));
	}

	/**
	 * Takes a standard Percy snapshot without additional options.
	 *
	 * @param nameOfSnapshot The name of the snapshot.
	 * @param deviceName     The device/browser name.
	 * @param driver         The WebDriver instance.
	 */
	public synchronized void takeSnapshotByDeviceSize(String nameOfSnapshot, String deviceName, WebDriver driver) {
		Percy percyObject = new Percy(driver);

		// Take a standard Percy snapshot //local or browser stack
		percyObject.snapshot(nameOfSnapshot, Arrays.asList(375, 768, 1280));
	}
}
