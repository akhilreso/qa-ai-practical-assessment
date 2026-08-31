package com.argenx.WebAutomation.CrowlerUtil;

import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;

import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.base.BrowserFactory;
import com.argenx.WebAutomation.utillib.CSVFileOperation;

/**
 * Using ChromeDriver, takes 0 or 400 links from the Crawler/TestLinks_Images class and verifies the 0 or 400 links are valid
 * Author: Jonathan Carps
 */
public class TestBadLinks extends BaseLib {
	
	public static HashMap<String, String> links_urls = new HashMap<String, String>();
	
	public TestBadLinks() {
		
	}
	
	public void testBadLinks(String timestamp) throws MalformedURLException {
		
		List<String> badLinks = new ArrayList<String>(TestLinks_Images.bad_links);
		CSVFileOperation csv = new CSVFileOperation(System.getProperty("user.dir"));	
		BrowserFactory browserFactory = new BrowserFactory();
		WebDriver driver = browserFactory.getBrowser("chrome", null);
		String finalPageTitle = "";
		
		for(String link : badLinks) {
			
			String[] split = link.split("~");
			String badLink = split[0];
			String url = split[1];
			
			if(!links_urls.containsKey(badLink)) {
				
				try {
					
					driver.get(badLink);
					
					finalPageTitle = driver.getTitle();
				}
				catch(Exception e) {
					
					e.printStackTrace();
					finalPageTitle = "ChromeDriver Exception";
				}
				links_urls.put(badLink, finalPageTitle);
				csv.csvWriter("URLReport", "Re-Tested Link," + url + "," + badLink + "," + "" + "," + "" + "," + "" + "," + finalPageTitle, timestamp);
				
			}
			else {
				
				badLink = links_urls.get(badLink);
				csv.csvWriter("URLReport", "Re-Tested Link," + url + "," + badLink + "," + "" + "," + "" + "," + "" + "," + finalPageTitle, timestamp);
				
			}
		}
			
			
		
		driver.quit();
	}
}
