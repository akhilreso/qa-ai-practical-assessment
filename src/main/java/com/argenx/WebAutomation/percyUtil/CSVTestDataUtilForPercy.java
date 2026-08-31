package com.argenx.WebAutomation.percyUtil;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class CSVTestDataUtilForPercy {

	private static final String CSV_FILE_NAME = "TestExecutionFlags.csv";

	/**
	 * Reads the CSV file and returns the row data for the given test case name.
	 * Assumes the first row is a header.
	 *
	 * @param testName The test case name to look for.
	 * @return A String array representing the row data; or null if not found.
	 */
	private synchronized String[] getTestCaseRow(String testName) {
		String basePath = System.getProperty("user.dir");
		String filePath = basePath + File.separator + CSV_FILE_NAME;
		File file = new File(filePath);

		if (!file.exists()) {
			System.err.println("CSV file not found at: " + filePath);
			return null;
		}

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			// Read the header line (if needed)
			String headerLine = reader.readLine();
			if (headerLine == null) {
				return null;
			}
			String line;
			while ((line = reader.readLine()) != null) {
				// Split the line using comma delimiter.
				// If your CSV values can contain commas, consider using a CSV parser library.
				String[] data = line.split(",");
				// Ensure we have enough columns (adjust the number if needed)
				if (data.length >= 16 && data[0].trim().equalsIgnoreCase(testName.trim())) {
					return data;
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Returns the StageURL for the given test case.
	 *
	 * @param testName The test case name.
	 * @return The StageURL, or an empty string if not found.
	 */
	public synchronized String getStageURL(String testName) {
		String[] row = getTestCaseRow(testName);
		// Check that there is a column at index 13.
		if (row != null && row.length > 13) {
			return row[13].trim();
		}
		return "";
	}

	/**
	 * Returns the ProdURL for the given test case.
	 * 
	 * @author Akhilesh Kumar
	 * @param testName The test case name.
	 * @return The ProdURL, or an empty string if not found.
	 */
	public synchronized String getProdURL(String testName) {
		String[] row = getTestCaseRow(testName);
		// Check that there is a column at index 14.
		if (row != null && row.length > 14) {
			return row[14].trim();
		}
		return "";
	}

	/**
	 * Returns the UAT URL for the given test case.
	 * 
	 * @author Akhilesh Kumar
	 * @param testName The test case name.
	 * @return The ProdURL, or an empty string if not found.
	 */
	public synchronized String getUatURL(String testName) {
		String[] row = getTestCaseRow(testName);
		// Check that there is a column at index 14.
		if (row != null && row.length > 15) {
			return row[15].trim();
		}
		return "";
	}

	/**
	 * @implNote Returns the SnapShotName for the given test case.
	 * @see String , Array
	 * @author Akhilesh Kumar
	 * @param testName The test case name.
	 * @return The SnapShotName, or an empty string if not found.
	 */
	public synchronized String getSnapShotName(String testName) {
		String[] row = getTestCaseRow(testName);
		// Check that there is a column at index 15.
		if (row != null && row.length > 16) {
			return row[16].trim();
		}
		return "";
	}

//	// UNit test for url what I writen f
//	public static void main(String[] args) {
//
//		System.out
//				.println(getSnapShotName("verifyScreenComparisonFromStageToProdForVYVGARTCIDPHowVYVGARTHytruloWorks"));
//		System.out.println(getUatURL("verifyScreenComparisonFromStageToProdForVYVGARTCIDPHowVYVGARTHytruloWorks"));
//		System.out.println(getProdURL("verifyScreenComparisonFromStageToProdForVYVGARTCIDPHowVYVGARTHytruloWorks"));
//		System.out.println(getStageURL("verifyScreenComparisonFromStageToProdForVYVGARTCIDPHowVYVGARTHytruloWorks"));
//
//	}

}
