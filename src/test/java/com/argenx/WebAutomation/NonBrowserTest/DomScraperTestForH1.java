/**
 * 
 */
package com.argenx.WebAutomation.NonBrowserTest;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;

import java.util.HashMap;
import java.util.Map;

public class DomScraperTestForH1 {

	// Method to analyze heading tags
	public static void analyzeHeadings(Element body) {
		Map<String, Integer> headingCounts = new HashMap<>();
		int previousHeadingLevel = 0;

		// Iterate over all heading tags (h1 to h6)
		for (int level = 1; level <= 6; level++) {
			String headingTag = "h" + level;
			headingCounts.put(headingTag, 0);

			for (Element heading : body.select(headingTag)) {
				headingCounts.put(headingTag, headingCounts.get(headingTag) + 1);
				System.out.println("Found " + headingTag + ": " + heading.text());

				// Validate heading hierarchy
				if (level > previousHeadingLevel + 1) {
					System.err.println("Accessibility Issue: Skipped heading level. Current: " + headingTag
							+ ", Previous: h" + previousHeadingLevel);
				}

				// Update previous heading level
				previousHeadingLevel = level;
			}
		}

		// Log summary of heading counts
		headingCounts.forEach((tag, count) -> System.out.println(tag + ": " + count));

		// Ensure there is exactly one <h1> tag
		if (headingCounts.get("h1") == 0) {
			System.err.println("Accessibility Issue: Missing <h1> tag.");
		} else if (headingCounts.get("h1") > 1) {
			System.err.println("Accessibility Issue: Multiple <h1> tags found.");
		}
	}

	public static void main(String[] args) {
		// Example usage (assuming you have a Document parsed with Jsoup)
		String testHtml = """
				<html>
				<body>
				    <h1>Main Heading</h1>
				    <h1>Subheading 2</h1>
				    <h3>Subheading 2</h3>
				    
				</body>
				</html>
				""";

		// Parse the HTML and analyze headings
		Element body = Jsoup.parse(testHtml).body();
		analyzeHeadings(body);
	}
}
