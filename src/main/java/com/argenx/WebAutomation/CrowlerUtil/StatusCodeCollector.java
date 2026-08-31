/**
 * 
 */
package com.argenx.WebAutomation.CrowlerUtil;

import java.util.Map;
import java.util.HashMap;

/***
 * @author Akhilesh Kumar
 * @implNote This class count all responces and store it in map
 * 
 **/

public class StatusCodeCollector {

	public static final Map<Integer, Integer> responseCodeCount = new HashMap<>(); // Store response codes count
	public static int totalURLsTested = 0; // Store total URLs tested

	public static void collectStatusCodes() {
		TallyStatusCodes tally = new TallyStatusCodes();
		tally.tallyStatusCodes();

		// Capture total URLs tested
		totalURLsTested = tally.getTotalUrlsTested();

		// Mapping counts to appropriate response codes
		responseCodeCount.put(100, tally.getInformationResponses()); // 1xx Informational
		responseCodeCount.put(200, tally.getSuccessfulResponses()); // 2xx Success
		responseCodeCount.put(300, tally.getRedirectionalMessages()); // 3xx Redirection
		responseCodeCount.put(400, tally.getClientErrorResponses()); // 4xx Client Errors
		responseCodeCount.put(500, tally.getServerErrorResponses()); // 5xx Server Errors
		responseCodeCount.put(0, tally.getUnresolvedResponses()); // 0 for unresolved responses
		System.out.println("Total URLs Tested: " + totalURLsTested);
		System.out.println("Captured Status Codes: " + responseCodeCount);
	}
}
