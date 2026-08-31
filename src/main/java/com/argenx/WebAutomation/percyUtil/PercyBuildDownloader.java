package com.argenx.WebAutomation.percyUtil;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONArray;
import org.json.JSONObject;

public class PercyBuildDownloader {
    private static final String PERCY_API_TOKEN = "auto_ba98222066f463fb7fe2b8b0fb1316903373af5cfff95aa65d8ee84d97a7ab54"; // Replace with your API token
    private static final String BUILD_ID = "38904900"; // Replace with your Build ID
    private static final String OUTPUT_FOLDER = "PercySnapshots"; // Folder where images will be saved

    public static void main(String[] args) {
        try {
            // Create output folder if not exists
            File directory = new File(OUTPUT_FOLDER);
            if (!directory.exists()) {
                directory.mkdir();
            }

            // Fetch snapshot list from Percy API
            String snapshotsJson = fetchData("https://percy.io/api/v1/builds/" + BUILD_ID + "/snapshots");

            // Print the API response for debugging
            System.out.println("🔍 API Response: " + snapshotsJson);

            // Parse JSON response
            JSONObject jsonResponse = new JSONObject(snapshotsJson);
            if (!jsonResponse.has("data")) {
                throw new RuntimeException("Invalid API response: 'data' key is missing.");
            }

            JSONArray snapshots = jsonResponse.getJSONArray("data");
            JSONArray includedArray = jsonResponse.getJSONArray("included");

            // Loop through all snapshots and download images
            for (int i = 0; i < snapshots.length(); i++) {
                JSONObject snapshot = snapshots.getJSONObject(i);

                // Extract the "name" field from the "attributes" object
                JSONObject attributes = snapshot.getJSONObject("attributes");
                String snapshotName = attributes.getString("name").replaceAll("[^a-zA-Z0-9]", "_"); // Sanitize filename

                // Get screenshot relationships
                if (!snapshot.has("relationships")) {
                    System.out.println("No relationships found for " + snapshotName);
                    continue;
                }

                JSONObject relationships = snapshot.getJSONObject("relationships");

                if (relationships.has("screenshots")) {
                    for (int j = 0; j < includedArray.length(); j++) {
                        JSONObject includedItem = includedArray.getJSONObject(j);

                        if (includedItem.getString("type").equals("screenshots")) {
                            if (!includedItem.has("relationships")) continue;

                            JSONObject screenshotRelationships = includedItem.getJSONObject("relationships");

                            if (screenshotRelationships.has("image")) {
                                JSONObject imageData = screenshotRelationships.getJSONObject("image").getJSONObject("data");
                                String imageId = imageData.getString("id");
                                System.out.println("🔍 Found image ID: " + imageId);

                                String imageUrl = getImageUrl(imageId, includedArray);
                                System.out.println("🔍 Extracted image URL: " + imageUrl);

                                downloadSnapshot(imageUrl, OUTPUT_FOLDER + "/" + snapshotName + ".png");
                            }

                            if (!screenshotRelationships.has("lossy-image")) {
                                JSONObject lossyImageData = screenshotRelationships.getJSONObject("lossy-image").getJSONObject("data");
                                String lossyImageId = lossyImageData.getString("id");
                                System.out.println("🔍 Found lossy image ID: " + lossyImageId);

                                String lossyImageUrl = getImageUrl(lossyImageId, includedArray);
                                System.out.println("🔍 Extracted lossy image URL: " + lossyImageUrl);

                                downloadSnapshot(lossyImageUrl, OUTPUT_FOLDER + "/" + snapshotName + "_lossy.png");
                            }
                        }
                    }
                } else {
                    System.out.println("No images found for " + snapshotName);
                }
            }

            System.out.println(" All Percy snapshots from Build " + BUILD_ID + " downloaded successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch JSON data from Percy API
    private static String fetchData(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Token " + PERCY_API_TOKEN);
        conn.setRequestProperty("Accept", "application/json");

        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new RuntimeException("HTTP GET Request Failed: " + responseCode);
        }

        Scanner scanner = new Scanner(conn.getInputStream());
        StringBuilder response = new StringBuilder();
        while (scanner.hasNext()) {
            response.append(scanner.nextLine());
        }
        scanner.close();
        return response.toString();
    }

    // Fetch image URL directly from included JSON array
    private static String getImageUrl(String imageId, JSONArray includedArray) {
        for (int i = 0; i < includedArray.length(); i++) {
            JSONObject includedItem = includedArray.getJSONObject(i);

            if (includedItem.getString("type").equals("images") && includedItem.getString("id").equals(imageId)) {
                if (includedItem.has("attributes") && includedItem.getJSONObject("attributes").has("url")) {
                    return includedItem.getJSONObject("attributes").getString("url");
                }
            }
        }
        throw new RuntimeException("No URL found for image ID: " + imageId);
    }

    // Download and save image file
    private static void downloadSnapshot(String imageUrl, String fileName) throws IOException {
        try {
            System.out.println("Downloading: " + imageUrl);

            URL url = new URL(imageUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            InputStream inputStream = conn.getInputStream();
            File file = new File(fileName);
            FileOutputStream outputStream = new FileOutputStream(file);

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            inputStream.close();
            outputStream.close();

            if (file.length() > 0) {
                System.out.println("Successfully downloaded: " + fileName);
            } else {
                System.out.println("Downloaded file is empty: " + fileName);
            }

        } catch (Exception e) {
            System.out.println("Failed to download: " + imageUrl);
            e.printStackTrace();
        }
    }
}
