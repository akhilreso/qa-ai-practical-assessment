/**
 * 
 */
package com.argenx.WebAutomation.percyUtil;

/**
 * 
 */

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

import java.io.File;
import java.io.IOException;

import java.util.HashMap;
import java.util.Map;

import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.apache.hc.core5.http.ContentType;

import com.fasterxml.jackson.databind.ObjectMapper;


public class PercyManualSnapshotUploader {

	private static final String PERCY_API_URL = "https://percy.io/api/v1/snapshots";
	private static final String PERCY_AUTH_TOKEN = "auto_ba98222066f463fb7fe2b8b0fb1316903373af5cfff95aa65d8ee84d97a7ab54"; // Replace
																															// with
																															// your
																															// Percy
																															// token
	private static final String PERCY_BUILD_ID = "38953881"; // Replace with your Percy Build ID
	private static final String SNAPSHOT_FOLDER = "PercySnapshots/"; // Folder where manual screenshots are saved

	public static void main(String[] args) {
		try {
			// Set your manual screenshot filename
			String filename = "manualupload.png"; // Change to your actual file name
			String filePath = SNAPSHOT_FOLDER + filename;

			// Check if file exists
			File file = new File(filePath);
			if (!file.exists()) {
				System.out.println("Error: File not found at " + filePath);
				return;
			}

			// Convert PNG to Base64
			String base64Screenshot = encodeFileToBase64(filePath);

			// Upload to Percy API
			uploadToPercy(base64Screenshot, "Manual Percy Snapshot");

			System.out.println("Snapshot uploaded successfully!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static String encodeFileToBase64(String filePath) throws IOException {
		byte[] fileContent = Files.readAllBytes(Paths.get(filePath));
		return Base64.getEncoder().encodeToString(fileContent);
	}

	public static void uploadToPercy(String base64Image, String snapshotName) {
		try (CloseableHttpClient client = HttpClients.createDefault()) {
			HttpPost httpPost = new HttpPost(PERCY_API_URL);
			httpPost.addHeader("Authorization", "Token " + PERCY_AUTH_TOKEN);
			httpPost.addHeader("Content-Type", "application/json");

			// Create JSON request body
			Map<String, Object> payload = new HashMap<>();
			Map<String, Object> data = new HashMap<>();
			Map<String, Object> attributes = new HashMap<>();

			attributes.put("name", snapshotName);
			attributes.put("build_id", PERCY_BUILD_ID);
			attributes.put("screenshots", new Object[] { Map.of("data", base64Image) });

			data.put("type", "snapshots");
			data.put("attributes", attributes);
			payload.put("data", data);

			// Convert to JSON
			ObjectMapper objectMapper = new ObjectMapper();
			String json = objectMapper.writeValueAsString(payload);

			// Set JSON payload to request
			httpPost.setEntity(new StringEntity(json, ContentType.APPLICATION_JSON));

			// Execute request
			try (CloseableHttpResponse response = client.execute(httpPost)) {
				System.out.println("Percy Response: " + response.getCode() + " " + response.getReasonPhrase());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
