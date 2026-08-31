/**
 * 
 */
package com.argenx.WebAutomation.utillib;

/**
 * 
 */
public class URLUtils {

	/**
	 * Appends a single UTM (or any query parameter) to a given URL.
	 *
	 * @param completeUrl The full URL (e.g.,
	 *                    "https://example.com?existingParam=value").
	 * @param utmParam    The UTM or query parameter to append (e.g.,
	 *                    "utm_source=google").
	 * @return The updated URL with the UTM parameter appended.
	 */
	/**
	 * Removes everything after '?' in the URL and replaces it with a new UTM
	 * parameter.
	 *
	 * @param completeUrl The full URL (e.g., "https://example.com?ps=li").
	 * @param newUtm      The new UTM parameter (e.g., "?ps=ed").
	 * @return The updated URL with the new UTM parameter.
	 */
	public synchronized String replaceCompleteUTM(String completeUrl, String newUtm) {
		if (completeUrl == null || completeUrl.isEmpty()) {
			throw new IllegalArgumentException("The complete URL cannot be null or empty.");
		}
		if (newUtm == null || newUtm.isEmpty() || !newUtm.startsWith("?")) {
			throw new IllegalArgumentException("The new UTM parameter must start with '?' and cannot be empty.");
		}

		// Remove everything after '?' if present
		int queryIndex = completeUrl.indexOf("?");
		String baseUrl = (queryIndex != -1) ? completeUrl.substring(0, queryIndex) : completeUrl;

		// Append the new UTM parameter
		return baseUrl + newUtm;
	}
}
