package com.argenx.WebAutomation.utillib;

import java.io.IOException;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.PasswordAuthentication;
import java.net.URL;
import java.net.UnknownHostException;
import org.apache.log4j.Logger;

import com.argenx.WebAutomation.base.BaseLib;

/**
 * @author Akhil
 * @since 29/04/2023
 * @see BaseLib
 * @implNote Checks the health of WEB URL and DB Connection
 *
 * 
 */

public class HealthCheckUtils {

	private static final Logger LOGGER = Logger.getLogger(HealthCheckUtils.class);
	public static HttpURLConnection httpUrlConnection;
	public static int statusCode;
	public static String statusMessage;

	/**
	 * 
	 * Checks the health of the given URL by making a HTTP connection to it
	 * 
	 * @param url The URL to check
	 * @return true if the URL is reachable, false otherwise
	 * 
	 */

	public synchronized static boolean checkUrlHealthBasic(String targetUrl) {
		try {
			httpUrlConnection = (HttpURLConnection) new URL(targetUrl).openConnection();
			httpUrlConnection.setConnectTimeout(5000); // Set a timeout value in milliseconds

			statusMessage = httpUrlConnection.getResponseMessage();
			statusCode = httpUrlConnection.getResponseCode();
			int responseCode = httpUrlConnection.getResponseCode();

			return responseCode == HttpURLConnection.HTTP_OK;
		} catch (IOException e) {

			if (e instanceof UnknownHostException || e instanceof java.net.SocketTimeoutException) {

				return false;
			} else {

				LOGGER.info(e);
				return false;
			}
		} finally {
			if (httpUrlConnection != null) {
				httpUrlConnection.disconnect();
			}
		}
	}

	/**
	 * 
	 * Checks the health of the given database connection by attempting to establish
	 * a connection to it
	 * 
	 * @param dbUrl    The JDBC URL of the database
	 * @param username The username to use for the database connection
	 * @param password The password to use for the database connection
	 * @return true if the database connection is established, false otherwise
	 * 
	 */

	public static boolean isApiBaseURLHealthy(String bsrurl) {
		try {
			URL healthCheckUrl = new URL(bsrurl);
			HttpURLConnection connection = (HttpURLConnection) healthCheckUrl.openConnection();
			connection.setRequestMethod("GET");

			int responseCode = connection.getResponseCode();

			// Check if the response code indicates a successful health check
			if (responseCode >= 200 && responseCode < 300) {
				// Health check passed
				return true;
			} else {
				// Health check failed
				return false;
			}
		} catch (IOException e) {
			// Exception occurred during health check

			return false;
		}
	}
	// StatusCode

	public static int getStatusCode(String targetUrl) throws IOException {
		HttpURLConnection httpUrlConnection = null;
		try {
			URL url = new URL(targetUrl);
			httpUrlConnection = (HttpURLConnection) url.openConnection();
			httpUrlConnection.setConnectTimeout(5000); // Set a timeout value in milliseconds
			return httpUrlConnection.getResponseCode();
		} finally {
			if (httpUrlConnection != null) {
				httpUrlConnection.disconnect();
			}
		}
	}
	// status message

	public static String getStatusMessage(String targetUrl) throws IOException {
		HttpURLConnection httpUrlConnection = null;
		try {
			URL url = new URL(targetUrl);
			httpUrlConnection = (HttpURLConnection) url.openConnection();
			httpUrlConnection.setConnectTimeout(5000); // Set a timeout value in milliseconds
			return httpUrlConnection.getResponseMessage();
		} finally {
			if (httpUrlConnection != null) {
				httpUrlConnection.disconnect();
			}
		}

	}

	// encoded url healthcheclk
	public static boolean checkUrlHealth(String targetUrl) {
		try {
			// Set up Authenticator to handle credentials with special characters
			String username = GetPropertyValues.getEnvironmentProperty("username");
			String password = GetPropertyValues.getEnvironmentProperty("password");
			Authenticator.setDefault(new Authenticator() {
				@Override
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(username, password.toCharArray());
				}
			});

			// Open the URL connection with URL class :)
			URL url = new URL(targetUrl);
			System.out.println(targetUrl);
			HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection();
			httpUrlConnection.setConnectTimeout(2000);

			int responseCode = httpUrlConnection.getResponseCode();
			return responseCode == HttpURLConnection.HTTP_OK;
		} catch (IOException e) {
			return false;

		}
	}

}