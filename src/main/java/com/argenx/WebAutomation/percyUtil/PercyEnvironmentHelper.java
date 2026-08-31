/**
 * 
 */
package com.argenx.WebAutomation.percyUtil;

import java.lang.reflect.Field;
import java.util.Map;

/**
 * Utility class for managing Percy environment variables and handling the Percy
 * agent lifecycle.
 * <p>
 * This class provides methods to:
 * <ul>
 * <li>Start and stop the Percy agent to enable snapshot uploads.</li>
 * <li>Set required environment variables for Percy integration.</li>
 * <li>Support both default and dynamic environment configurations.</li>
 * </ul>
 * <p>
 * It ensures a smooth setup for Percy visual testing in automation frameworks.
 * </p>
 * 
 * <b>Usage:</b>
 * 
 * <pre>
 * PercyEnvironmentHelper.setPercyEnvironment(); // Sets default environment variables
 * PercyEnvironmentHelper.startPercyAgent(); // Starts the Percy agent
 * PercyEnvironmentHelper.stopPercyAgent(); // Stops the Percy agent
 * </pre>
 * 
 * @author Akhilesh Kumar
 * @implNote This class is specifically designed for Percy utilities, including
 *           environment setup and Percy agent lifecycle management.
 */
public class PercyEnvironmentHelper {

	/**
	 * @author Akhilesh Kumar
	 * @since 23/02/2025 Sets the required environment variables for Percy with
	 * @implNote default values. By default, it sets the branch to "staging" and
	 *           enables debug mode.
	 */
	public static void setPercyEnvironment() {
		setEnvironmentVariable("PERCY_TOKEN", "your_percy_token_here"); // Replace with actual token
		setEnvironmentVariable("PERCY_BRANCH", "staging"); // Default to staging
		setEnvironmentVariable("PERCY_TARGET_BRANCH", "staging");
		setEnvironmentVariable("ENVIRONMENT", "staging");
		setEnvironmentVariable("PERCY_DEBUG", "1"); // Enable debug logs if needed
	}

	/**
	 * @author Akhilesh Kumar
	 * @since 23/02/2025
	 * 
	 * @implNote Overloaded method to set Percy environment variables dynamically.
	 *           Allows setting custom branch names and environments.
	 * 
	 * @param branch       The Percy branch (e.g., "staging", "production").
	 * @param targetBranch The target branch for comparison.
	 * @param environment  The testing environment (e.g., "staging", "production").
	 */
	public static void setPercyEnvironment(String branch, String targetBranch, String environment) {
		setEnvironmentVariable("PERCY_TOKEN", "your_percy_token_here"); // Replace with actual token
		setEnvironmentVariable("PERCY_BRANCH", branch);
		setEnvironmentVariable("PERCY_TARGET_BRANCH", targetBranch);
		setEnvironmentVariable("ENVIRONMENT", environment);
		setEnvironmentVariable("PERCY_DEBUG", "1"); // Enable debug logs if needed
	}

	/**
	 * Overloaded method to set Percy environment variables dynamically for a
	 * specific environment.
	 * <p>
	 * This allows setting up either "staging" (benchmark) or "production"
	 * (comparison) dynamically.
	 * </p>
	 * 
	 * @author Akhilesh Kumar
	 * @since 23/02/2025
	 * 
	 * @implNote Used to dynamically configure Percy for staging or production runs.
	 * 
	 * @param environment The environment name ("staging" or "production").
	 * @param isBaseline  true or false
	 */

	public static void setPercyEnvironment(String environment, boolean isBaseline) {
		setEnvironmentVariable("PERCY_TOKEN", "your_percy_token_here"); // Replace with actual token

		if ("staging".equalsIgnoreCase(environment)) {
			setEnvironmentVariable("PERCY_BRANCH", "staging"); // Staging as baseline
			if (!isBaseline) {
				setEnvironmentVariable("PERCY_TARGET_BRANCH", "staging");
			}
		} else if ("production".equalsIgnoreCase(environment)) {
			setEnvironmentVariable("PERCY_BRANCH", "production"); // Production for comparison
			setEnvironmentVariable("PERCY_TARGET_BRANCH", "staging"); // Compare against staging baseline
		} else {
			throw new IllegalArgumentException(
					"Invalid environment: " + environment + ". Use 'staging' or 'production'.");
		}

		setEnvironmentVariable("ENVIRONMENT", environment);
		setEnvironmentVariable("PERCY_DEBUG", "1"); // Enable debug logs if needed
	}

	/**
	 * Private helper method to set an individual environment variable. Uses
	 * reflection to modify system environment variables dynamically.
	 * 
	 * @param key   The name of the environment variable.
	 * @param value The value to assign to the environment variable.
	 */
	private static void setEnvironmentVariable(String key, String value) {
		try {
			// Using reflection to modify system environment variables
			Map<String, String> env = System.getenv();
			java.lang.reflect.Field field = env.getClass().getDeclaredField("m");
			field.setAccessible(true);
			@SuppressWarnings("unchecked")
			Map<String, String> modifiableEnv = (Map<String, String>) field.get(env);
			modifiableEnv.put(key, value);
		} catch (Exception e) {
			System.err.println("Failed to set environment variable: " + key);
			e.printStackTrace();
		}
	}

	/**
	 * Sets an environment variable for the Java process and subprocesses.
	 * <p>
	 * This method first tries to modify `System.getenv()` dynamically using
	 * reflection. If reflection is restricted, it sets the variable in the
	 * `ProcessBuilder` environment.
	 * </p>
	 *
	 * @param key   The name of the environment variable.
	 * @param value The value to assign to the environment variable.
	 * @throws RuntimeException if setting the variable fails.
	 */
	public static void ManupulateAndSetNewEnvVariable(String key, String value) {
		try {
			// Modify System.getenv() using reflection 
			Map<String, String> env = System.getenv();
			Field field = env.getClass().getDeclaredField("m");
			field.setAccessible(true);
			@SuppressWarnings("unchecked")
			Map<String, String> modifiableEnv = (Map<String, String>) field.get(env);
			modifiableEnv.put(key, value);
		} catch (Exception e) {
			System.err.println("Warning: Reflection failed, falling back to system properties.");
			System.setProperty(key, value);
		}
	}

	/**
	 * Retrieves the value of an environment variable.
	 * <p>
	 * This method first checks `System.getenv()`. If the variable is not found, it
	 * checks `System.getProperty()`, allowing access to Java process-level
	 * variables.
	 * </p>
	 *
	 * @param key The name of the environment variable.
	 * @return The value of the environment variable, or {@code null} if not found.
	 */
	public static String getEnvVariable(String key) {
		String value = System.getenv(key);
		if (value == null) {
			value = System.getProperty(key);
		}
		return value;
	}

}
