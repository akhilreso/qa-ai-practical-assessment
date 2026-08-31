package com.argenx.WebAutomation.CrowlerUtil;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

	/**
	 	* Creates an HttpClient connection. Returns the response.
	 	* Returns the status of the response
	 	* @param url The URL to get the status code
	 	* @param userName Basic Authentication user name used in the HTTP Request header
	 	* @param password Basic Authentication password used in the HTTP Request header
	 	*/
public class JavaHttpClient {
	
	public JavaHttpClient() {
		
	}
	//Used to not follow redirects
	public HttpClient getHttpClientNoRedirect() {
		
		HttpClient client = HttpClient.newBuilder()
				.followRedirects(HttpClient.Redirect.NEVER)
                .build();
		
		return client;
	}
	//Used to follow redirects
	public HttpClient getHttpClientRedirect() {
		
		HttpClient client = HttpClient.newBuilder()
				.followRedirects(HttpClient.Redirect.ALWAYS)
                .build();
		
		return client;
	}
	//Get the HttpRequest object
	public HttpRequest getHttpRequest(String url, String userName, String password) {
		
		HttpRequest request = null;
		
		//String for header, basic authorization
    	String encoding = encodeAuthHeader(userName, password);
    	
    	try {
    		//Create new GET request for link
    		request = HttpRequest.newBuilder()
    				.header("Authorization", "Basic " + encoding)
    				.uri(URI.create(url))
    		        .GET() 
    		        .timeout(Duration.ofSeconds(15))
    		        .build();
    		
    	}
    	catch(Exception ex) {
    		
    		ex.printStackTrace();
    	}
		
		return request;
	}
	//Get the HttpResponse object
	public HttpResponse<String> getResponse(String url, String userName, String password, boolean allowRedirects) throws IOException, InterruptedException {
		
		HttpResponse<String> response = null;
		HttpClient client;
		//Create new instance of HTTPClient
		
		if(allowRedirects == true) {
			
			client = getHttpClientRedirect();
		}
		else {
			
			client = getHttpClientNoRedirect();
		}
		try {			
			
			//Create response object
			response = client.send(getHttpRequest(url, userName, password),
			HttpResponse.BodyHandlers.ofString());
		}
		catch(Exception ex) {
			//Catch and print any exceptions
			ex.printStackTrace();
		}
		//Return the status code
		return response;
	}
	//Encode header String
	public String encodeAuthHeader(String userName, String password) {
		
		String login = userName + ":" + password;
    	String encoding = Base64.getEncoder()
                .encodeToString(login.getBytes());   
    	
    	return encoding;
	}
	//Get the status code
	public int getStatusCode(HttpResponse<String> response) throws IOException, InterruptedException {
		
		int statusCode = 0;

		try {
			//Get the status code from the response
			statusCode = response.statusCode();	
		}
		catch(Exception ex) {
			
			ex.printStackTrace();
		}

		return statusCode;
	}
	//Get the final URL of a redirect
	public String getRedirectUrl(HttpResponse<String> response) throws IOException, InterruptedException {
		
		String finalUrl = "";
		
		try {
			
			URI uri = response.request().uri();
			
			finalUrl = uri.toString();
		}
		catch(Exception ex) {
			
			ex.printStackTrace();
		}
		
		return finalUrl;
	}
	//Get the page title
	public String getHtmlTitle(HttpResponse<String> response) {
		
		String title = null;
		
		try {
			
			String body = response.body();

			title= extractTitle(body);
			title = title.replaceAll(",", " ");
		}
		catch(Exception ex) {
			
		}

        return title;
	}
	//RegEx to parse the page title
	public String extractTitle(String html) {
		
	    Pattern pattern = Pattern.compile("<title>(.+?)</title>", Pattern.CASE_INSENSITIVE);
	      
	    Matcher matcher = pattern.matcher(html);
	      
	    return matcher.find() ? matcher.group(1) : "Title not found";
	}
}