package com.argenx.WebAutomation.CrowlerUtil;
/**
 * Writes a header row for CSV files
 * @param headerType used to get locate the header String
 */

import java.io.IOException;

import com.argenx.WebAutomation.utillib.CSVFileOperation;

public class WriteCsvHeader {
	
	public WriteCsvHeader() {
		
	}
	
	public static void writeCsvHeader(String test, String timestamp) throws IOException {
		
		CSVFileOperation csv = new CSVFileOperation(System.getProperty("user.dir"));	
		
		String header = getHeaderContent(test);
		
		csv.csvWriter(test, header, timestamp);
	}
	
	public static String getHeaderContent(String headerType) {
		
		String header = null;
		
		switch(headerType) {
		
		case "URLReport":
			header = "LINK OR IMAGE,LANDING PAGE,PAGE LINK,PAGE LINK STATUS,REDIRECT URL,REDIRECT URL STATUS,FINAL PAGE TITLE";
			break;
		
		}

		return header;
	}
}