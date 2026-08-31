package com.argenx.WebAutomation.utillib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.argenx.WebAutomation.base.BaseLib;

public class CSVFileOperation extends BaseLib {
	private static String downloadpath;

	public static String csvFileName = null;

	public CSVFileOperation(String path) {
		downloadpath = path;
	}

	static LineNumberReader lineNumberReader = null;

	public static List<List<String>> getCSVData(String csvFileName) throws IOException {
		List<List<String>> csvData = new ArrayList<>();
		int lineCount = 0;
		String line = "";

		try {
			if (!csvFileName.isEmpty()) {
				String filePath = downloadpath + System.getProperty("file.separator") + csvFileName;
				File file = new File(filePath);
				if (file.exists()) {
					FileReader fr = new FileReader(file);

					lineNumberReader = new LineNumberReader(fr);
					while ((line = lineNumberReader.readLine()) != null) {
						csvData.add(new ArrayList<String>());
						String[] lineData = line.split(",");
						csvData.get(lineCount).addAll(Arrays.asList(lineData));
						lineCount++;

					}
					lineNumberReader.close();
				} else {
					System.out.println("File does not exists");
				}
			}
		} catch (IOException e) {
			logger.info("IOException");
		} finally {
			lineNumberReader.close();
		}
		return csvData;
	}

	static FileWriter fileWriter = null;

	public static void updateCSVData(String csvFileName, List<List<String>> csvData) throws IOException {
		try {
			if (!csvFileName.isEmpty()) {
				String filePath = downloadpath + System.getProperty("file.separator") + csvFileName;
				fileWriter = new FileWriter(filePath);
				for (List<String> csvLine : csvData) {
					int colCount = csvLine.size();
					for (int col = 0; col < colCount - 1; col++) {
						fileWriter.append(csvLine.get(col));
						fileWriter.append(",");
					}
					fileWriter.append(csvLine.get(colCount - 1));
					fileWriter.append("\n");
				}
			}
		} catch (IOException e) {
			logger.info("IOException");
		} finally {
			fileWriter.close();
			try {
				fileWriter.flush();
				fileWriter.close();
			} catch (Exception e) {
				logger.info("Error in saving the file!");

			}
		}
	}

	// Write to CSV file by String
	// write insde target/test-outputs
	// Write to CSV inside `target/test-results/`
	public void csvWriter(String testName, String result, String timestamp) {
		// Define CSV storage directory
		String targetDirectory = "target/test-results/";

		try {
			// Ensure directory exists
			ensureDirectoryExists(targetDirectory);

			// Construct full CSV file path
			String csvFilePath = targetDirectory + "URLReport_" + timestamp + ".csv";
			csvFileName = "URLReport_" + timestamp + ".csv";

			// Open file writer in append mode
			try (FileWriter fileWriter = new FileWriter(csvFilePath, true)) {
				fileWriter.write(result);
				fileWriter.write("\r\n");
				System.out.println(" Data written to: " + csvFilePath);
			}

		} catch (IOException e) {
			System.err.println("Error Writing to CSV file: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Ensure Directory Exists
	private static void ensureDirectoryExists(String dirPath) throws IOException {
		File directory = new File(dirPath);
		if (!directory.exists()) {
			Files.createDirectories(Paths.get(dirPath));
			System.out.println(" Created directory: " + dirPath);
		}
	}

	// Read CSV and return a List
	public List<String> csvReader(String csvFileName) throws IOException {

		List<String> textFile = new ArrayList<String>();

		try {

			File file = new File(downloadpath + System.getProperty("file.separator") + csvFileName);
			FileReader fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);
			String line;
			while ((line = br.readLine()) != null) {

				textFile.add(line);
			}

			br.close();
		} catch (Exception e) {

			e.printStackTrace();
			logger.info("Error Reading from the file!");
		}

		return textFile;
	}

	// Read a single "column" in a CSV
	public List<String> csvReaderByColumn(String csvFileName, int columnIndex) {

		List<String> dataList = new ArrayList<String>();

		String csvPath = downloadpath + System.getProperty("file.separator") + csvFileName;
		String line;
		String csvDelimiter = ",";

		try (BufferedReader br = new BufferedReader(new FileReader(csvPath))) {
			while ((line = br.readLine()) != null) {
				String[] data = line.split(csvDelimiter);
				if (data.length > columnIndex) {
					dataList.add(data[columnIndex]);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		return dataList;
	}

}