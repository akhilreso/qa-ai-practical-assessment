/**
 * 
 */
package com.argenx.WebAutomation.utillib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * @author Akhilesh Kumar
 */
public class TestHelper {

	// File name
	private static final String CSV_FILE_NAME = "TestExecutionFlags.csv";

	public static boolean isTestEnabled(String testName) {
		// Determine the base path dynamically (e.g., project root or temp directory)
		String basePath = System.getProperty("user.dir"); // Current project directory
		String filePath = basePath + System.getProperty("file.separator") + CSV_FILE_NAME;
		File file = new File(filePath);

		// Validate if the file exists
		if (!file.exists()) {
			System.err.println("CSV file not found at: " + filePath);
			return false; // Default to false if the file doesn't exist
		}

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] data = line.split(",");
				if (data.length >= 2 && data[0].trim().equalsIgnoreCase(testName)) {
					return data[1].trim().equalsIgnoreCase("T"); // T for enabled, F for disabled
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return false; // Default to false if test name is not found
	}

	public static String[] getBrowserFlags(String testName) {
		// Determine the base path dynamically (e.g., project root or temp directory)
		String basePath = System.getProperty("user.dir"); // Current project directory
		String filePath = basePath + System.getProperty("file.separator") + CSV_FILE_NAME;
		File file = new File(filePath);

		// Validate if the file exists
		if (!file.exists()) {
			System.err.println("CSV file not found at: " + filePath);
			return null; // Return null if the file doesn't exist
		}

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] data = line.split(",");
				if (data.length >= 6 && data[0].trim().equalsIgnoreCase(testName)) {
					// Return the browser flags (Run on Chrome, Edge, Firefox, Safari)
					return new String[] { data[2].trim(), data[3].trim(), data[4].trim(), data[5].trim(),
							data[6].trim(), data[7].trim(), data[8].trim(), data[9].trim() };
				}
			}
		} catch (IOException e) { 
			e.printStackTrace();
		}
		return null; // Return null if test name is not found
	}

	/**
	 * Get the thread count for a specific test case from the CSV file.
	 * 
	 * @author Akhilesh Kumar
	 * @param testName The name of the test case.
	 * @return The thread count for the test case, or 1 if not defined.
	 */
	public static int getThreadCount(String testName) {
		String basePath = System.getProperty("user.dir"); // Current project directory
		String filePath = basePath + System.getProperty("file.separator") + CSV_FILE_NAME;
		File file = new File(filePath);

		// Validate if the file exists
		if (!file.exists()) {
			System.err.println("CSV file not found at: " + filePath);
			return 1; // Default to 1 thread if the file doesn't exist
		}

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] data = line.split(",");
				if (data.length >= 7 && data[0].trim().equalsIgnoreCase(testName)) {
					return Integer.parseInt(data[10].trim()); // Number ofThread column
				}
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
		}
		return 1; // Default to 1 thread in case of an error
	}

	/**
	 * Method to determine if the browser is required for a test case.
	 * 
	 * @author Akhilesh Kumar
	 * @param testName The name of the test case.
	 * @return "true" if the browser is required, "false" otherwise.
	 */
	public static String isBrowserRequired(String testName) {
		// Determine the base path dynamically (e.g., project root or temp directory)
		String basePath = System.getProperty("user.dir"); // Current project directory
		String filePath = basePath + System.getProperty("file.separator") + CSV_FILE_NAME;
		File file = new File(filePath);

		// Validate if the file exists
		if (!file.exists()) {
			System.err.println("CSV file not found at: " + filePath);
			return "true"; // Default to "true" if the file doesn't exist
		}

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] data = line.split(",");
				if (data.length >= 9 && data[0].trim().equalsIgnoreCase(testName)) {
					return data[12].trim().equalsIgnoreCase("T") ? "true" : "false"; // Return "true"/"false" as String
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return "true"; // Default to "true" if test name is not found
	}

	/**
	 * Get the TestURL for a specific test case from the CSV file.
	 * 
	 * @author Akhilesh Kumar
	 * @param testName The name of the test case.
	 * @return The TestURL for the test case, or an empty string if not defined.
	 */
	public static String getTestURL(String testName) {
		String basePath = System.getProperty("user.dir"); // Current project directory
		String filePath = basePath + System.getProperty("file.separator") + "TestExecutionFlags.csv";
		File file = new File(filePath);

		// Validate if the file exists
		if (!file.exists()) {
			System.err.println("CSV file not found at: " + filePath);
			return ""; // Default to empty string if the file doesn't exist
		}

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] data = line.split(",");
				if (data.length >= 10 && data[0].trim().equalsIgnoreCase(testName)) {
					return data[13].trim(); // TestURL column
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return ""; // Default to empty string in case of an error or if not found
	}

}
