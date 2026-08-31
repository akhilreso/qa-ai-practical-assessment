/**
 * 
 */
package com.argnex.WebAutomation.TestRail;

import java.io.File;
/**
 * 
 */
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.argenx.WebAutomation.base.BaseLib;

import java.io.OutputStream;

public class TestRailIntegration {

	private static final String TESTRAIL_URL = "";
	private static final String USERNAME = "";
	private static final String PASSWORD = ""; 

	public static void updateTestResult(String testCaseId, int statusId, String comment) throws IOException {
		String url = TESTRAIL_URL + "index.php?/api/v2/add_result/" + testCaseId;
		String jsonPayload = String.format("{\"status_id\": %d, \"comment\": \"%s\"}", statusId, comment);
		System.out.println(url + "##");
		System.out.println(jsonPayload + "##");
		sendPostRequest(url, jsonPayload);
	}

	private static void sendPostRequest(String urlString, String jsonPayload) throws IOException {
		URL url = new URL(urlString);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();

		// Encode username and password (instead of API Key)
		String auth = USERNAME + ":" + PASSWORD;
		String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));

		connection.setRequestMethod("POST");
		connection.setRequestProperty("Authorization", "Basic " + encodedAuth);
		connection.setRequestProperty("Content-Type", "application/json");
		connection.setDoOutput(true);

		try (OutputStream os = connection.getOutputStream()) {
			byte[] input = jsonPayload.getBytes(StandardCharsets.UTF_8);
			os.write(input, 0, input.length);
		}

		int responseCode = connection.getResponseCode();
		System.out.println("TestRail Response Code: " + responseCode);

		if (responseCode == 401) {
			System.out.println("❌ ERROR: Authentication failed. Check API Key & Permissions.");
		} else if (responseCode == 403) {
			System.out.println("❌ ERROR: API Access Denied. Verify TestRail API Settings.");
		} else if (responseCode == 400) {
			System.out.println("❌ ERROR: Bad request. Verify Test Case ID and JSON payload.");
		} else if (responseCode == 200 || responseCode == 201) {
			System.out.println("✅ Test result updated successfully.");
		} else {
			System.out.println("❗Unexpected response: " + responseCode);
		}
	}

	public static String takeScreenshot() {
		try {
			WebDriver driver = BaseLib.getActiveDriver();
			File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String filePath = "screenshots/" + UUID.randomUUID() + ".png";
			File destFile = new File(filePath);
			FileUtils.copyFile(srcFile, destFile);
			return filePath; 
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}
}
