package com.argenx.WebAutomation.NonBrowserTest;

import com.argenx.WebAutomation.base.BaseLib;
import com.epam.reportportal.service.ReportPortal;
import com.epam.reportportal.testng.ReportPortalTestNGListener;
import com.epam.ta.reportportal.ws.model.log.SaveLogRQ;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.util.*;
import java.util.stream.Collectors;


public class BrokenImageAndBrokenLinkFor extends BaseLib {
	private static final String targetUrl = "https://www.mg-united.com/";
	private static final String csvFilePath = "broken_links_report.csv"; // CSV
	// file path
	

	@Test
	public void testBrokenLinksWith_ReportPortal() {
		sendToReportPortal("🔹 **Starting Broken Link Test for:** " + targetUrl, "INFO");
		System.out.println("🔹 **Starting Broken Link Test for:** ");
		try {
			Document doc = Jsoup.connect(targetUrl).get();
			List<String> links = doc.select("a[href]").stream().map(link -> link.absUrl("href"))
					.collect(Collectors.toList());
			List<String> images = doc.select("img[src]").stream().map(img -> img.absUrl("src"))
					.collect(Collectors.toList());

			Map<Integer, List<String>> categorizedUrls = new LinkedHashMap<>();

			links.forEach(link -> categorizeUrlStatus(link, categorizedUrls));
			images.forEach(img -> categorizeUrlStatus(img, categorizedUrls));

			String reportSummary = generateReportSummary(categorizedUrls);
			saveToCSV(categorizedUrls, csvFilePath);
			System.out.println("🔹 **Mid Broken Link Test for:** ");

			// Log to ReportPortal
			sendToReportPortal(reportSummary, "INFO");
			attachCSVToReportPortal(csvFilePath);

			System.out.println("🔹 **End  Broken Link Test for:** ");

		} catch (IOException e) {
			System.out.println("In error");
			sendToReportPortal("❌ **Error fetching page:** " + e.getMessage(), "ERROR");
		}
	}

	private static void categorizeUrlStatus(String url, Map<Integer, List<String>> categorizedUrls) {
		try {
			@SuppressWarnings("deprecation")
			HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
			connection.setRequestMethod("HEAD");
			connection.connect();
			int statusCode = connection.getResponseCode();

			categorizedUrls.putIfAbsent(statusCode, new ArrayList<>());
			categorizedUrls.get(statusCode).add(url);
		} catch (IOException e) {
			categorizedUrls.putIfAbsent(0, new ArrayList<>());
			categorizedUrls.get(0).add(url + " (❌ *Failed to Connect*)");
		}
	}

	private static String generateReportSummary(Map<Integer, List<String>> categorizedUrls) {
		StringBuilder summary = new StringBuilder();
		summary.append("# 🛠 **Broken Link & Image Report** 📊\n\n");
		summary.append("> 📝 *Generated automatically using TestNG*\n\n");

		summary.append("## 🔢 **Summary Table**\n");
		summary.append("| HTTP Status | Description | Count |\n|-------------|-------------|-------|\n");
		for (Map.Entry<Integer, List<String>> entry : categorizedUrls.entrySet()) {
			summary.append("| ").append(entry.getKey()).append(" | ").append(getStatusDescription(entry.getKey()))
					.append(" | ").append(entry.getValue().size()).append(" |\n");
		}

		for (Map.Entry<Integer, List<String>> entry : categorizedUrls.entrySet()) {
			summary.append("\n## 🔹 **HTTP ").append(entry.getKey()).append(" - ")
					.append(getStatusDescription(entry.getKey())).append("**\n");
			if (entry.getValue().isEmpty()) {
				summary.append("✅ No URLs found in this category.\n");
			} else {
				int count = 1;
				for (String link : entry.getValue()) {
					summary.append("  - ").append(getEmojiForStatus(entry.getKey())).append(" **[").append(count)
							.append("]** ").append(link).append("\n");
					count++;
				}
			}
		}
		return summary.toString();
	}

	private static void saveToCSV(Map<Integer, List<String>> categorizedUrls, String filename) {
		try (FileWriter writer = new FileWriter(filename)) {
			writer.append("HTTP Status,Description,URL\n");
			for (Map.Entry<Integer, List<String>> entry : categorizedUrls.entrySet()) {
				for (String url : entry.getValue()) {
					writer.append(String.valueOf(entry.getKey())).append(","); // Fix #1: Convert Integer to String
					writer.append(getStatusDescription(entry.getKey())).append(",");
					writer.append(url.replace(",", "-")).append("\n");
				}
			}
			System.out.println("✅ CSV Report saved: " + filename);
		} catch (IOException e) {
			System.out.println("❌ Error saving CSV: " + e.getMessage());
		}
	}

	private static void attachCSVToReportPortal(String filePath) {
		File csvFile = new File(filePath);
		if (csvFile.exists()) {
			try {
				SaveLogRQ logRequest = new SaveLogRQ();
				logRequest.setLevel("INFO");
				logRequest.setLogTime(new Date());
				logRequest.setMessage("📄 **CSV Report Attached:** " + filePath);

				// Fix #2: Convert file to byte array
				SaveLogRQ.File logFile = new SaveLogRQ.File();
				logFile.setName(csvFile.getName());
				logFile.setContent(Files.readAllBytes(csvFile.toPath()));
				logFile.setContentType("text/csv");
				logRequest.setFile(logFile);

				ReportPortal.emitLaunchLog(log -> logRequest);
				System.out.println("✅ CSV attached to ReportPortal: " + filePath);
			} catch (IOException e) {
				sendToReportPortal("❌ **Error attaching CSV to ReportPortal:** " + e.getMessage(), "ERROR");
			}
		} else {
			sendToReportPortal("❌ **CSV file not found for attachment:** " + filePath, "ERROR");
		}
	}

	private static void sendToReportPortal(String message, String level) {
		ReportPortal.emitLaunchLog(message, level, new Date());
	}

	private static String getStatusDescription(int statusCode) {
		return switch (statusCode) {
		case 100 -> "🔵 *Continue (Informational)*";
		case 200 -> "🟢 *OK (Working)*";
		case 300 -> "🟠 *Redirected (Check Destination)*";
		case 400 -> "🟡 *Client Error (Broken Link)*";
		case 500 -> "🔴 *Server Error (Backend Issue)*";
		case 0 -> "⚫ *Failed to Connect*";
		default -> "🟣 *Other Status Code*";
		};
	}

	private static String getEmojiForStatus(int statusCode) {
		return switch (statusCode) {
		case 200 -> "✅";
		case 300 -> "➡️";
		case 400 -> "⚠️";
		case 500 -> "❌";
		case 0 -> "🚫";
		default -> "🔹";
		};
	}
}
