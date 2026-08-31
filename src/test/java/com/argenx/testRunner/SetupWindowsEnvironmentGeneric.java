package com.argenx.testRunner;

/**
 * Windows environment setup utility. Automatically checks and installs Java 21,
 * Maven, Node.js, and Percy CLI using Chocolatey and PowerShell where
 * available.
 */
public class SetupWindowsEnvironmentGeneric {

	/**
	 * Public method to trigger Windows environment setup.
	 */
	public static void setupWindowsEnvironment() throws Exception {
		System.out.println("===== Windows Environment Setup Started =====");

		ProcessBuilder builder;
		Process process;
		int exitCode;

		// Java Check and Install
		if (!checkCommandVersion("java", "21")) {
			System.out.println("Java 21 not found. Checking Chocolatey...");
			if (checkCommandExists("choco")) {
				builder = new ProcessBuilder("powershell.exe", "-NoProfile", "-Command",
						"choco install openjdk --version=21.0.2 -y");
				builder.inheritIO();
				process = builder.start();
				exitCode = process.waitFor();
				if (exitCode != 0)
					throw new RuntimeException("Java installation failed.");
				System.out.println("Java 21 installed successfully.");
			} else {
				System.err.println("Chocolatey not found. Please install Java 21 manually.");
			}
		} else {
			System.out.println("Java 21 detected.");
		}

		// Maven Check and Install
		if (!checkCommandVersion("mvn", "3.")) {
			System.out.println("Maven not found. Checking Chocolatey...");
			if (checkCommandExists("choco")) {
				builder = new ProcessBuilder("powershell.exe", "-NoProfile", "-Command", "choco install maven -y");
				builder.inheritIO();
				process = builder.start();
				exitCode = process.waitFor();
				if (exitCode != 0)
					throw new RuntimeException("Maven installation failed.");
				System.out.println("Maven installed successfully.");
			} else {
				System.err.println("Chocolatey not found. Please install Maven manually.");
			}
		} else {
			System.out.println("Maven detected.");
		}

		// Node.js Check and Install
		if (!checkCommandExists("node")) {
			System.out.println("Node.js not found. Checking Chocolatey...");
			if (checkCommandExists("choco")) {
				builder = new ProcessBuilder("powershell.exe", "-NoProfile", "-Command", "choco install nodejs-lts -y");
				builder.inheritIO();
				process = builder.start();
				exitCode = process.waitFor();
				if (exitCode != 0)
					throw new RuntimeException("Node.js installation failed.");
				System.out.println("Node.js installed successfully.");
			} else {
				System.err.println("Chocolatey not found. Please install Node.js manually.");
			}
		} else {
			System.out.println("Node.js detected.");
		}

		// Percy CLI Check and Install
		if (!checkCommandExists("percy")) {
			System.out.println("Percy CLI not found. Installing via NPM...");
			builder = new ProcessBuilder("powershell.exe", "-NoProfile", "-Command", "npm install -g @percy/cli");
			builder.inheritIO();
			process = builder.start();
			exitCode = process.waitFor();
			if (exitCode != 0)
				throw new RuntimeException("Percy CLI installation failed.");
			System.out.println("Percy CLI installed successfully.");
		} else {
			System.out.println("Percy CLI detected.");
		}

		System.out.println("===== Windows Environment Setup Completed =====");
	}

	/**
	 * Placeholder for your command existence check. Replace this logic with actual
	 * implementation.
	 */
	private static boolean checkCommandExists(String command) {
		try {
			Process process = new ProcessBuilder("cmd.exe", "/c", "where " + command).start();
			return process.waitFor() == 0;
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Placeholder for your version check logic. Customize this to read version
	 * output and match.
	 */
	private static boolean checkCommandVersion(String command, String expectedVersionPart) {
		try {
			Process process = new ProcessBuilder(command, "-version").start();
			java.io.BufferedReader reader = new java.io.BufferedReader(
					new java.io.InputStreamReader(process.getErrorStream()));
			String line;
			while ((line = reader.readLine()) != null) {
				if (line.contains(expectedVersionPart)) {
					return true;
				}
			}
			process.waitFor();
		} catch (Exception ignored) {
		}
		return false;
	}
}
