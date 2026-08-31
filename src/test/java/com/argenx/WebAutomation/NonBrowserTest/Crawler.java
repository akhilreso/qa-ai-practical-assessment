/**
 * 
 */
package com.argenx.WebAutomation.NonBrowserTest;

import java.io.IOException;
import org.testng.annotations.Test;
import com.argenx.WebAutomation.CrowlerUtil.CrawlerTest;
import com.argenx.WebAutomation.base.BaseLib;

/**
 * Crawls a site within the seed URL domain. Tests the URLs' links and images
 * via Java HttpClient Prints the URL, link and status codes that are not 200
 */
public class Crawler extends BaseLib {

	@Test
	public void linksAndImagesTest() throws IOException {
		CrawlerTest crltest = new CrawlerTest();
		crltest.linksAndImagesCrawler();
	}
}