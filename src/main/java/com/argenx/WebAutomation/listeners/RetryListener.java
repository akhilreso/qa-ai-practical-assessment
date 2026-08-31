/**
 * 
 */
package com.argenx.WebAutomation.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * This implementation allows a test to be re-run once at runtime if any
 * exception is thrown during execution i.e Issue in launching devises or any
 * unexpected thing happen
 * 
 * @author Akhilesh Kumar
 * @since 28/02/2025
 * @see IRetryAnalyzer
 * 
 */
public class RetryListener implements IRetryAnalyzer, ITestListener {
	private int retryCount = 0;
	private static final int maxRetryCount = 1; // Set retry limit

	@Override
	public boolean retry(ITestResult result) {
		if (retryCount < maxRetryCount) {
			retryCount++;
			return true;
		}
		return false;
	}
}
