package com.argenx.WebAutomation.NonBrowserTest;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.testng.annotations.Test;

import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.utillib.TestHelper;

import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.Set;

public class DomScraper extends BaseLib {

	private static final int DEFAULT_MAX_DEPTH = 10;
	private static final Set<String> visitedUrls = new HashSet<>(); // To avoid duplicate processing

	public static void analyzePage(String url, int depth, int maxDepth) throws IOException {
		if (depth > maxDepth || visitedUrls.contains(url)) {
			return;
		}

		// Validate URL before processing
		if (!isValidUrl(url)) {
			System.err.println("Skipping invalid URL: " + url);
			return;
		}

		visitedUrls.add(url);
		System.out.println("Crawling Page: " + url + " | Depth: " + depth);

		try {
			Document document = Jsoup.connect(url).get();

			// Analyze the page
			analyzeElement(document.body(), depth, maxDepth);
			analyzeSelectiveElements(document.body());
			analyzeAccessibility(document.body());

			// Extract and process child links
			for (Element link : document.select("a[href]")) {
				String childUrl = link.absUrl("href");
				if (isInternalLink(url, childUrl)) {
					analyzePage(childUrl, depth + 1, maxDepth);
				}
			}
		} catch (IOException e) {
			System.err.println("Error processing URL: " + url + " - " + e.getMessage());
		}
	}

	public static void analyzeElement(Element element, int depth, int maxDepth) {
		if (depth > maxDepth)
			return;

		System.out.println("Depth " + depth + " - Tag: " + element.tagName());

		for (Element child : element.children()) {
			analyzeElement(child, depth + 1, maxDepth);
		}
	}

	public static void analyzeSelectiveElements(Element element) {
		if (element.tagName().equalsIgnoreCase("img") && !element.hasAttr("alt")) {
			System.out.println("Accessibility Issue: Missing 'alt' attribute for image");
		} else if (element.tagName().equalsIgnoreCase("a")) {
			System.out.println("Anchor Tag Found: " + element.attr("href"));
		}

		for (Element child : element.children()) {
			analyzeSelectiveElements(child);
		}
	}

	public static void analyzeAccessibility(Element element) {
		if (element.tagName().equalsIgnoreCase("img") && !element.hasAttr("alt")) {
			System.out.println("Accessibility Issue: Image missing 'alt' attribute");
		} else if (element.tagName().equalsIgnoreCase("a") && !element.hasAttr("href")) {
			System.out.println("Accessibility Issue: Anchor tag missing 'href' attribute");
		}

		for (Element child : element.children()) {
			analyzeAccessibility(child);
		}
	}

	private static boolean isInternalLink(String baseUrl, String targetUrl) {
		String baseDomain = getDomain(baseUrl);
		String targetDomain = getDomain(targetUrl);

		return baseDomain != null && baseDomain.equals(targetDomain);
	}

	private static boolean isValidUrl(String urlString) {
		try {
			URI uri = new URI(urlString);
			return uri.getScheme() != null
					&& (uri.getScheme().equalsIgnoreCase("http") || uri.getScheme().equalsIgnoreCase("https"));
		} catch (URISyntaxException e) {
			return false;
		}
	}

	public static String getDomain(String urlString) {
		try {
			URI uri = new URI(urlString);
			return uri.getHost();
		} catch (URISyntaxException e) {
			System.err.println("Invalid URL: " + urlString + " - " + e.getMessage());
			return null;
		}
	}

	@Test
	public void TC_12_accessibility_Web_Test(Method method) {
		String url = TestHelper.getTestURL("TC_12_accessibility_Web_Test");
		try {
			analyzePage(url, 1, DEFAULT_MAX_DEPTH);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
