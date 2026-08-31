/**
 * 
 */
package com.argenx.WebAutomation.NonBrowserTest;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.testng.annotations.Test;

import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.seleniumUtils.ThreadManager;
import com.aventstack.extentreports.Status;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * DOM Scraper for analyzing web pages and performing accessibility checks.
 * Author: Akhilesh
 */
public class H_Heading_Accesibility_Test extends BaseLib {

	private static final int DEFAULT_MAX_DEPTH = 1;
	private static final Set<String> visitedUrls = new HashSet<>(); // Track visited URLs to avoid duplicate processing

	/**
	 * Recursively analyzes a webpage, including its internal links, for DOM
	 * elements and accessibility issues.
	 *
	 * @param url      The URL to analyze.
	 * @param depth    The current depth of the analysis.
	 * @param maxDepth The maximum allowed depth for recursive analysis.
	 * @throws IOException If there is an error connecting to the URL.
	 */

	public static void analyzePage(String url, int depth, int maxDepth) throws IOException {
		// Stop recursion if the maximum depth is reached or the URL is already visited
		if (depth > maxDepth || visitedUrls.contains(url)) {
			return;
		}

		// Validate URL format before processing
		if (!isValidUrl(url)) {
			ThreadManager.getDetailReport().addStep("Invalid URL", "URL: " + url + " is not valid.", Status.FAIL);
			return;
		}

		// Mark URL as visited
		visitedUrls.add(url);
		ThreadManager.getDetailReport().addStep("Crawling Page", "URL: " + url + " | Depth: " + depth, Status.PASS);

		try {
			// Fetch and parse the webpage using Jsoup
			Document document = Jsoup.connect(url).get();

			// Perform heading analysis
			analyzeHeadings(document.body());

//            // Perform other analysis
//            analyzeElement(document.body(), depth, maxDepth);
//            analyzeSelectiveElements(document.body());
//            analyzeAccessibility(document.body());

			// Extract and analyze internal links recursively
			for (Element link : document.select("a[href]")) {
				String childUrl = link.absUrl("href");
				if (isInternalLink(url, childUrl)) {
					analyzePage(childUrl, depth + 1, maxDepth);
				}
			}
		} catch (IOException e) {
			// Log failure to connect and report the error
			ThreadManager.getDetailReport().addStep("Failed to Connect", "URL: " + url + " | Error: " + e.getMessage(),
					Status.FAIL);
		}
	}

	/**
	 * Analyzes heading tags (
	 * <h1>to
	 * <h6>) for hierarchy, presence, and correctness.
	 *
	 * @param body The body of the document to analyze.
	 */
	public static void analyzeHeadings(Element body) {
		Map<String, Integer> headingCounts = new TreeMap<>();
		int previousHeadingLevel = 0;

		// Iterate over heading tags
		for (int level = 1; level <= 6; level++) {
			String headingTag = "h" + level;
			headingCounts.put(headingTag, 0);

			for (Element heading : body.select(headingTag)) {
				headingCounts.put(headingTag, headingCounts.get(headingTag) + 1);
				ThreadManager.getDetailReport().addStep("Found Heading", headingTag + ": " + heading.text(),
						Status.PASS);
				System.out.println(body.toString());

				// Check for heading level skips
				if (level > previousHeadingLevel + 1) {
					ThreadManager.getDetailReport().addStep("Skipped Heading Level",
							"Current: " + headingTag + ", Previous: h" + previousHeadingLevel, Status.FAIL);
					System.out.println(body.toString());
				}
				previousHeadingLevel = level;
			}
		}

		// Ensure there is exactly one <h1>
		if (headingCounts.get("h1") == 0) {
			ThreadManager.getDetailReport().addStep("Missing Heading", "No <h1> tag found on the page.", Status.FAIL);
		} else if (headingCounts.get("h1") > 1) {
			ThreadManager.getDetailReport().addStep("Multiple Headings", "Multiple <h1> tags found.", Status.FAIL);
		}

		// Log summary
		headingCounts.forEach((tag, count) -> ThreadManager.getDetailReport().addStep("Heading Count",
				tag + ": " + count, Status.PASS));
	}

	/**
	 * Validates whether a URL is well-formed and uses an acceptable scheme (HTTP or
	 * HTTPS).
	 *
	 * @param urlString The URL to validate.
	 * @return True if the URL is valid, false otherwise.
	 */
	private static boolean isValidUrl(String urlString) {
		try {
			URI uri = new URI(urlString);
			return uri.getScheme() != null
					&& (uri.getScheme().equalsIgnoreCase("http") || uri.getScheme().equalsIgnoreCase("https"));
		} catch (URISyntaxException e) {
			return false;
		}
	}

	/**
	 * Determines whether a target URL belongs to the same domain as the base URL.
	 *
	 * @param baseUrl   The base URL for comparison.
	 * @param targetUrl The target URL to check.
	 * @return True if the target URL is an internal link, false otherwise.
	 */
	private static boolean isInternalLink(String baseUrl, String targetUrl) {
		String baseDomain = getDomain(baseUrl);
		String targetDomain = getDomain(targetUrl);

		return baseDomain != null && baseDomain.equals(targetDomain);
	}

	/**
	 * Extracts the domain (host) from a URL string.
	 *
	 * @param urlString The URL string.
	 * @return The domain (host), or null if the URL is invalid.
	 */
	public static String getDomain(String urlString) {
		try {
			URI uri = new URI(urlString);
			return uri.getHost();
		} catch (URISyntaxException e) {
			ThreadManager.getDetailReport().addStep("Invalid Domain",
					"URL: " + urlString + " | Error: " + e.getMessage(), Status.FAIL);
			return null;
		}
	}

	@Test
	public static void TC_13_heading_TestAll_Page_Test() {
		try {
			analyzePage("https://mg-united.ca/en", 0, DEFAULT_MAX_DEPTH);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
