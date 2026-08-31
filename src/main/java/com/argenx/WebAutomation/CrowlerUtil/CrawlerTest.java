/**
 * 
 */
package com.argenx.WebAutomation.CrowlerUtil;

import java.io.IOException;
import java.net.URL;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.jsoup.Connection;
import org.jsoup.nodes.Document;

import com.argenx.WebAutomation.utillib.GetPropertyValues;

/**
 * @author akhileshkumar
 */
public class CrawlerTest {

	//private static int pagesScanned; //-> Used for testing
	public static HashSet<String> pages = new HashSet<String>();
	private static String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";

	public void linksAndImagesCrawler() throws IOException {
		// Create timestamp for the .csv
		String TIMESTAMP = ZonedDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
		// Write header to .csv
		WriteCsvHeader.writeCsvHeader("URLReport", TIMESTAMP);

		String seedUrl = GetPropertyValues.getEnvironmentProperty("testURL");
		String userName = "";
		String password = "";
		// Domain for the crawl
		URL domainUrl = new URL(seedUrl);
		String domain = domainUrl.getHost();
		// Initiate the crawl
		crawlSite(seedUrl, domain, userName, password, TIMESTAMP);
		//Test badlinks via ChromeDriver
		TestBadLinks testBadLinks = new TestBadLinks();
		testBadLinks.testBadLinks(TIMESTAMP);
		// Create object to count the status codes
		TallyStatusCodes tally = new TallyStatusCodes();
		tally.tallyStatusCodes();
		// For collectting all url and information
		StatusCodeCollector.collectStatusCodes();
	}

	private void crawlSite(String url, String domain, String userName, String password, String timestamp)
			throws IOException {

		TestLinks_Images testLinksImages = new TestLinks_Images();

		List<String> linksOnPage = new ArrayList<String>();
		// Filter for URLs to scan
		if (!pages.contains(url) && FilterLinks.isLinkInDomain(domain, url) && FilterLinks.filterLinks(url)) {

			try {
				// Add URL to HashSet
				pages.add(url);
				 //pagesScanned++;
				// Create JSoup connection
				Connection connection = JsoupConnection.jsoupConnection(url, userName, password, userAgent);
				// Get the HTML document
				Document htmlDocument = connection.get();

				// Get the status code
				int statusCode = connection.response().statusCode();

				System.out.println("URL: " + url + " Response Code: " + statusCode);
				// Parse document if not 404

				if (statusCode != 404) {

					// Collect all links on the page
					linksOnPage = ParseLinks_Images.getPageUrls(htmlDocument);
					// Test the links
					testLinksImages.testLinks(url, linksOnPage, userName, password, timestamp);
					// Get the images
					List<String> imageSrcs = ParseLinks_Images.getImages(htmlDocument);
					// Test the images
					testLinksImages.testImages(url, imageSrcs, userName, password, timestamp);
				}

				for (String link : linksOnPage) {
					// Recursive call
					crawlSite(link, domain, userName, password, timestamp);
				}
			} catch (Exception e) {

				e.printStackTrace();
			}
		}
	}

}
