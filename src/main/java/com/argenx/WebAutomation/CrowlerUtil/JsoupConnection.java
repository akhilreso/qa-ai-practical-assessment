package com.argenx.WebAutomation.CrowlerUtil;

import java.util.Base64;

import org.jsoup.Connection;
import org.jsoup.Jsoup;

/**
 * Creates a JSoup connection
 * Returns the connection
 * @param url The URL for the connection
 * @param userName Basic Authentication user name used in the HTTP Request header
 * @param password Basic Authentication password used in the HTTP Request header
 */
public class JsoupConnection {
	
	public JsoupConnection() {
		
	}

	public static Connection jsoupConnection(String url, String userName, String password, String userAgent) {
		
    	String login = userName + ":" + password;
    	String encoding = Base64.getEncoder().encodeToString(login.getBytes());
		
		//Create JSoup connection
		Connection connection = Jsoup.connect(url)
				.header("Authorization", "Basic " + encoding)
				.ignoreContentType(true)
				.timeout(15 * 1000)
				.userAgent(userAgent)
				.ignoreHttpErrors(true);
		
		return connection;
	}
}
