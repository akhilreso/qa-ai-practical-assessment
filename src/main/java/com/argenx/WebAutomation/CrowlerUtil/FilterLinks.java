package com.argenx.WebAutomation.CrowlerUtil;

import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.argenx.WebAutomation.utillib.CSVFileOperation;

public class FilterLinks {
	
	public FilterLinks() {
		
	}
	/**
	 * Filters links based on the seedUrl's domain
	 * Returns true if the link is in the domain, else false
	 * @param seedUrl The domain being crawled
	 * @param linkUrl The link to be processed
	 */
	public static boolean isLinkInDomain(String seedUrl, String linkUrl) throws IOException {
    	
		String domain1 = getDomain(seedUrl);
    	String domain2 = getDomain(linkUrl);
    	
    	boolean match = domain1.equals(domain2);
    	
    	if(match == true) {
    		
    		match = true;
    	}
    	//Test if the link contains www.
    	else if(match == false) {
  	
    		match = domain1.equals("www." + domain2);
    	}
    	
    	else {
    		
    		match = false;
    	}
    	
		return match;
    }

	/**
	 * Filters links based on predetermined criteria
	 * Returns true if the link passes the criteria, else false
	 * @param url The URL to be processed
	 */
	public static boolean filterLinks(String url) {
		
		boolean isLinkOk = false;
		
		if(!url.contains("#") && !url.contains("javascript") && !url.contains("mailto") && !url.contains("onetrust") && !url.contains("tel:")) {
			
			isLinkOk = true;
		}

		return isLinkOk;
	}
	/**
	 * Regular expression to match the URL's domain
	 * Returns the domain
	 * @param url The URL to be processed
	 */
	public static String getDomain(String url) throws IOException {
	    	
	    String domain = null;
	    	
	    try {
	    		
	    	String regex = "^(https?://)?([^/]+)";
	        Pattern pattern = Pattern.compile(regex);
	        Matcher matcher = pattern.matcher(url);
	        if(matcher.find()) {
	               
	            domain = matcher.group(2);
	        }
	    }
	    catch(Exception ex) {
	    	ex.printStackTrace();
	    }

	    return domain;
	}
	
	public static boolean testLink(String url) {
		
		boolean testLink = true;
		
		CSVFileOperation csv = new CSVFileOperation(System.getProperty("user.dir"));	
		
		List<String> ignoreLinks = csv.csvReaderByColumn("CrawlerIgnoreHrefs.csv", 0);
		
		for(String link : ignoreLinks) {
			
			if(link.equals(url)) {
				
				testLink = false;
				break;
			}
		}
		
		return testLink;
	}
}