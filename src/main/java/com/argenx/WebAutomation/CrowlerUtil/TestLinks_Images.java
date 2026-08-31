package com.argenx.WebAutomation.CrowlerUtil;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import com.argenx.WebAutomation.utillib.CSVFileOperation;

/**
 * Determines if a link or image has already been sent to HttpClientGetStatusCode
 * Links and images with a status code are pulled from the HashMap url_status_codes
 * Links and images without a status code are sent to HttpClientGetStatusCode and added to the HashMap
 * 
 * @param url The URL being processed
 * @param linksOnPage The JSoup Elements list parsed in Crawler
 * @param userName The lower environment's basic authentication user name -> Empty String in production
 * @param password The lower environment's basic authentication password -> Empty String in production
 */
public class TestLinks_Images {
	//Initial URL -> Initial status code
	public static HashMap<String, Integer> initial_url_status_codes = new HashMap<String, Integer>();
	//Initial URL -> Redirect URL
	public static HashMap<String, String> final_page_urls = new HashMap<String, String>();
	//Initial URL -> Redirect Status code
	public static HashMap<String, Integer> final_page_status_codes = new HashMap<String, Integer>();
	//Initial URL -> Page Title
	public static HashMap<String, String> final_page_titles = new HashMap<String, String>();
	//Contains the status codes for the email report
	public static List<Integer> statusCodeCollection = new ArrayList<Integer>();
	//Contains the bad links that are to be verified by ChromeDriver
	public static HashSet<String> bad_links = new HashSet<String>();
	
	public TestLinks_Images() {
		
	}
	
	public void testLinks(String url, List<String> linksOnPage, String userName, String password, String timestamp) throws IOException, InterruptedException {
		
		JavaHttpClient client = new JavaHttpClient();		
		CSVFileOperation csv = new CSVFileOperation(System.getProperty("user.dir"));		
		HttpResponse<String> initialResponse;
		HttpResponse<String> redirectResponse;
		
		int statusCode;
		int finalStatusCode;
		String finalUrl;
		String finalPageTitle;
		for(String pageLink : linksOnPage) {
			//Get URL from Element and remove parameters
			if(FilterLinks.filterLinks(pageLink) && FilterLinks.testLink(pageLink)) {
				//If the URL has not been tested
				if(!initial_url_status_codes.containsKey(pageLink)) {
					//Get the response
					initialResponse = client.getResponse(pageLink, userName, password, false);
					//Get the status code
					statusCode = client.getStatusCode(initialResponse);	
					//Add status code to collector
					statusCodeCollection.add(statusCode);
					
					if(statusCode == 0 || (statusCode >= 300 && statusCode < 400)) {
						//Get the redirect response
						redirectResponse = client.getResponse(pageLink, userName, password, true);
						//Get the redirect status code
						finalStatusCode = client.getStatusCode(redirectResponse);
						//Get the final, redirect URL
						finalUrl = client.getRedirectUrl(redirectResponse);
						//Get the final URL title
						finalPageTitle = client.getHtmlTitle(redirectResponse);
						//Add Initial pageLink and status code
						initial_url_status_codes.put(pageLink, statusCode);
						//Add the pageLink and finalUrl to the HashMap
						final_page_urls.put(pageLink, finalUrl);
						//Add the pageLink and final status code to the HashMap
						final_page_status_codes.put(pageLink, finalStatusCode);
						//Add finalStatusCode to collector
						statusCodeCollection.add(finalStatusCode);
						//Add the pageLink and title to the HashMap
						final_page_titles.put(pageLink, finalPageTitle);
						//Add url add link to bad_links if statusCode is 0
						if(statusCode == 0 || (finalStatusCode >= 400 & finalStatusCode < 500)) {
							
							bad_links.add(pageLink + "~" + url);
						}
					}
					else {
						//Default status code
						finalStatusCode = 999;
						finalUrl = "";
						finalPageTitle = client.getHtmlTitle(initialResponse);
						//Add the pageLink and status code to the HashMap	
						initial_url_status_codes.put(pageLink, statusCode);
						final_page_titles.put(pageLink, finalPageTitle);
						//Add url add link to bad_links if statusCode is 400s
						if(statusCode >= 400 && statusCode < 500) {
							
							bad_links.add(pageLink + "~" + url);
						}
					}
					
					System.out.println("Nontested Link: "  + pageLink + ": " +  statusCode + " Final URL: " + finalUrl + " Final Status Code: " + finalStatusCode + " Final URL Title: " + finalPageTitle);
					//If the URL is not 200, add to the report
					if(statusCode != 200) {						

						csv.csvWriter("URLReport", "Link," + url + "," + pageLink.replaceAll(",", "") + "," + statusCode + "," + finalUrl + "," + finalStatusCode + "," + finalPageTitle, timestamp);
					}
				} 
				//If the URL has been tested
				else {				
					//If the HashMap has contents
					if(initial_url_status_codes.size() > 0) {

						try {
							
							//Get the final, redirect URL
							finalUrl = final_page_urls.get(pageLink);
							//Get the final status code
							finalStatusCode = final_page_status_codes.get(pageLink);
							//Add finalStatusCode to the collector
							statusCodeCollection.add(finalStatusCode);
						}
						catch(NullPointerException ex) {
							
							//Get the final, redirect URL
							finalUrl = "";
							//Get the final status code
							finalStatusCode = 0;
							//Get the final URL title
						}
						//Get the status code
						statusCode = initial_url_status_codes.get(pageLink);
						//Add statusCode to the collector
						statusCodeCollection.add(statusCode);
						//Get the final URL title
						finalPageTitle = final_page_titles.get(pageLink);
						System.out.println("Tested Links: " + pageLink + ": " +  statusCode + " Final URL: " + finalUrl + " Final Status Code: " + finalStatusCode + " Final URL Title: " + finalPageTitle);
						//If the URL is not 200, add to the report
						if(statusCode != 200) {
							
							csv.csvWriter("URLReport", "Link," + url + "," + pageLink.replaceAll(",", "") + "," + statusCode + "," + finalUrl + "," + finalStatusCode + "," + finalPageTitle, timestamp);
						}
					}
					//If the HashMap does not have contents
					else {
						//Get the response
						initialResponse = client.getResponse(pageLink, userName, password, false);
						//Get the status code
						statusCode = client.getStatusCode(initialResponse);
						//Add statusCode to the collector
						statusCodeCollection.add(statusCode);
						if(statusCode == 0 || (statusCode >= 300 && statusCode < 400)) {
							//Get the redirect response
							redirectResponse = client.getResponse(pageLink, userName, password, true);
							//Get the redirect status code
							finalStatusCode = client.getStatusCode(redirectResponse);
							//Get the final, redirect URL
							finalUrl = client.getRedirectUrl(redirectResponse);
							//Get the final URL title
							finalPageTitle = client.getHtmlTitle(redirectResponse);
							//Add the pageLink and finalUrl to the HashMap
							final_page_urls.put(pageLink, finalUrl);
							//Add the pageLink and final status code to the HashMap
							final_page_status_codes.put(pageLink, finalStatusCode);
							//Add the pageLink and title to the HashMap
							final_page_titles.put(pageLink, finalPageTitle);
							//Add finalStatus code to collection
							statusCodeCollection.add(finalStatusCode);
							//Add url add link to bad_links if statusCode is 0
							if(statusCode == 0 || (finalStatusCode >= 400 & finalStatusCode < 500)) {
								
								bad_links.add(pageLink + "~" + url);
							}
						}
						else {
							//Default status code
							finalStatusCode = 999;
							finalUrl = "";
							finalPageTitle = client.getHtmlTitle(initialResponse);
							//Add the pageLink and status code to the HashMap	
							initial_url_status_codes.put(pageLink, statusCode);
							//Add url add link to bad_links if statusCode is 400s
							if(statusCode == 0 || (statusCode >= 400 && statusCode < 500)) {
								
								bad_links.add(pageLink + "~" + url);
							}
						}
						
						System.out.println("Nontested Link: "  + pageLink + ": " +  statusCode + " Final URL: " + finalUrl + " Final Status Code: " + finalStatusCode + " Final URL Title: " + finalPageTitle);
						//If the URL is not 200, add to the report
						if(statusCode != 200) {						

							csv.csvWriter("URLReport", "Link," + url + "," + pageLink.replaceAll(",", "") + "," + statusCode + "," + finalUrl + "," + finalStatusCode + "," + finalPageTitle, timestamp);
						}
					}
				}
			}
		}
	}
	//Test images. Keeps track of the images already tested. If image is not tested, get the status code. If the image has been tested, use the previous result.
	public void testImages(String url, List<String> imageSrcs, String userName, String password, String timestamp) throws IOException, InterruptedException {
		
		JavaHttpClient client = new JavaHttpClient();
		CSVFileOperation csv = new CSVFileOperation(System.getProperty("user.dir"));		
		
		for(String image : imageSrcs) {
			//If the URL has been tested
			if(!initial_url_status_codes.containsKey(image)) {
				//Get the response
				HttpResponse<String> response = client.getResponse(image, userName, password, false);
				//Get the status code
				int statusCode = client.getStatusCode(response);
				//Add status code to the collector
				statusCodeCollection.add(statusCode);
				initial_url_status_codes.put(image, statusCode);
				System.out.println("Nontested Image: " + image + ": " +  statusCode);
				//If the URL is not 200, add to the report
				if(statusCode != 200) {						

					csv.csvWriter("URLReport", "Image," + url + "," + image + "," + statusCode, timestamp);
				}
			}
			//If the URL has been tested
			else {				
				//If the HashMap has contents
				if(initial_url_status_codes.size() > 0) {
					//Get the status code
					int statusCode = initial_url_status_codes.get(image);
					System.out.println("Tested Image: " + url + "," + image + "," + statusCode);
					//Add statusCode to the collector
					statusCodeCollection.add(statusCode);
					if(statusCode != 200) {
						System.out.println("Tested Image: " + url + "," + image + "," + statusCode);
						csv.csvWriter("URLReport", "Image," + url + "," + image + "," + statusCode, timestamp);
					}
				}
				//If the HashMap does not have contents
				else {
						
					//Get the response
					HttpResponse<String> response = client.getResponse(image, userName, password, false);
					//Get the status code
					int statusCode = client.getStatusCode(response);
					//Add statusCode to the collector
					statusCodeCollection.add(statusCode);	
					initial_url_status_codes.put(image, statusCode);
							
					System.out.println("Non-Tested Image: " + url + "," + image + ": " +  statusCode);
					csv.csvWriter("URLReport", "Image," + url + "," + image + "," + statusCode, timestamp);
				}
			}
		}
	}
}