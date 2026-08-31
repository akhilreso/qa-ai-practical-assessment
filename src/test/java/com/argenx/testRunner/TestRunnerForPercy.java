package com.argenx.testRunner;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.Scanner;

/**
 * @author akhilesh Kumar
 * @apiNote Percy and Maven Runner with all prerequisites check.
 *
 *          Supports: - macOS/Linux (SDKMAN, NVM, Percy install) - Windows
 *          (assumes Chocolatey setup externally)
 *
 *          Handles Percy CLI installation, Node.js, Maven, and Java 21.
 */
public class TestRunnerForPercy {

	static String isBrowserStack = null;

	public static void main(String[] args) {

		String environment;

		// If user passed an argument, use it
		if (args.length > 0) {
			environment = args[0].toLowerCase();
		} else {
			// Prompt user input if no argument is provided
			Scanner scanner = new Scanner(System.in);
			System.out.print("Please enter environment (staging / uat / prod): ");
			environment = scanner.nextLine().trim().toLowerCase();

			// Ask for isBrowserStack value
			System.out.print("Run on BrowserStack? (yes/no) ( In case of no it will run on local machine ): ");
			String value = scanner.nextLine().trim().toLowerCase();

			if (value.contains("y")) {
				isBrowserStack = "true";

			} else {
				isBrowserStack = "false";
			}

			scanner.close();
		}

		String osName = System.getProperty("os.name").toLowerCase();
		boolean isMac = osName.contains("mac");
		boolean isLinux = osName.contains("linux");
		boolean isWindows = osName.contains("win");

		// Validate environment argument
		if (!environment.equals("staging") && !environment.equals("uat") && !environment.equals("prod")) {
			System.out.println("Invalid input! Allowed values: staging / uat / prod");
			return;
		}

		try {
			if (isMac || isLinux) {
				setupSDKMANNodeAndPercy();
				System.out.println("All pre-requisites installed. Running tests...");
				runPercy(environment, isMac, isLinux);
			} else if (isWindows) {
				System.out.println("Running in Windows. Assuming Java, Maven, Node.js, and Percy installed.");
				runPercy(environment, false, false);
			} else {
				System.out.println("Unsupported Operating System");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Ensures SDKMAN, Java 21, Maven, Node.js, and Percy CLI are installed
	 * (mac/Linux).
	 */
	private static void setupSDKMANNodeAndPercy() throws Exception {
		if (!checkCommandExists("sdk")) {
			System.out.println("Installing SDKMAN...");
			runShellCommand("curl -s https://get.sdkman.io | bash && source ~/.sdkman/bin/sdkman-init.sh");
		} else {
			System.out.println("SDKMAN detected.");
		}

		if (!checkCommandVersion("java", "21")) {
			System.out.println("Installing Java 21...");
			runShellCommand("source ~/.sdkman/bin/sdkman-init.sh && sdk install java 21-tem");
		} else {
			System.out.println("Java 21 detected.");
		}

		if (!checkCommandVersion("mvn", "3.")) {
			System.out.println("Installing Maven...");
			runShellCommand("source ~/.sdkman/bin/sdkman-init.sh && sdk install maven");
		} else {
			System.out.println("Maven detected.");
		}

		if (!checkCommandExists("node")) {
			System.out.println("Installing Node.js via NVM...");
			runShellCommand("curl -o- https://raw.githubusercontent.com/nvm-sh/nvm/v0.39.7/install.sh | bash");
			runShellCommand("source ~/.nvm/nvm.sh && nvm install node");
		} else {
			System.out.println("Node.js detected.");
		}

		if (!checkCommandExists("percy")) {
			System.out.println("Installing Percy CLI globally...");
			runShellCommand("source ~/.nvm/nvm.sh && nvm use default && npm install -g @percy/cli");
		} else {
			System.out.println("Percy CLI detected.");
		}
	}

	/**
	 * Executes Percy along with Maven tests, OS specific.
	 */
	private static void runPercy(String environment, boolean isMac, boolean isLinux) throws Exception {
		ProcessBuilder processBuilder = new ProcessBuilder();

		Map<String, String> env = processBuilder.environment();

		// Set Percy branch details
		if (environment.equals("staging")) {
			env.put("PERCY_BRANCH", "Staging_Branch");
		} else if (environment.equals("uat")) {
			env.put("PERCY_BRANCH", "uat_Branch");
			env.put("PERCY_TARGET_BRANCH", "Staging_Branch");
		}

		else {

			env.put("PERCY_BRANCH", "Prod_Branch");
			env.put("PERCY_TARGET_BRANCH", "Staging_Branch");
		}

		if (isBrowserStack.equalsIgnoreCase("true")) {
			System.out.println("running on browserstack so screenshot will be called ");

			env.put("PERCY_TOKEN", "auto_fb77a7e0076b442d9596703b7e778e5992b0c1e96104640120b5a33e0a7833d0");
		} else {
			System.out.println("running on local machine so snashot will be called F");
			env.put("PERCY_TOKEN", "web_9f6bce3648aff73decddec7c785790f0cfc1fdb13d0b53283fabdf8fc7a4a78a");
		}

		String percyCommand;
		if (isMac || isLinux) {
			env.put("PATH", env.get("PATH") + ":/opt/homebrew/bin:/usr/local/bin:" + System.getProperty("user.home")
					+ "/.nvm/versions/node/$(node -v)/bin");

			env.put("PATH",
					env.get("PATH") + ":/opt/homebrew/bin" + ":/usr/local/bin" + ":" + System.getProperty("user.home")
							+ "/.nvm/versions/node/v23.10.0/bin" + ":" + System.getProperty("user.home")
							+ "/.sdkman/candidates/maven/current/bin");

			env.put("PERCY_BROWSER_EXECUTABLE", "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome");

			String nvmSource = "source ~/.nvm/nvm.sh && nvm use default";
			percyCommand = nvmSource
					+ " && export PATH=$PATH:~/.nvm/versions/node/v23.10.0/bin && npx percy exec -- mvn clean test -DEnvironment="
					+ environment + " -DisBrowserStack=" + isBrowserStack;

			processBuilder.command("bash", "-c", percyCommand);
		} else {
			percyCommand = "percy exec -- mvn clean test -DEnvironment=" + environment + " -DisBrowserStack="
					+ isBrowserStack;
			processBuilder.command("cmd.exe", "/c", percyCommand);
		}

		Process process = processBuilder.start();

		// Print standard output
		BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
		String line;
		while ((line = reader.readLine()) != null) {
			System.out.println(line);
		}

		// Capture standard error for Percy or Maven failures
		BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
		String errLine;
		while ((errLine = errorReader.readLine()) != null) {
			System.err.println("ERROR: " + errLine);
		}

		int exitCode = process.waitFor();
		System.out.println("Process exited with code: " + exitCode);

	}

	/**
	 * Checks if a command exists.
	 */
	private static boolean checkCommandExists(String command) {
		try {
			Process process = new ProcessBuilder("sh", "-c", "command -v " + command).start();
			return process.waitFor() == 0;
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Checks if the command's version matches the expected part.
	 */
	private static boolean checkCommandVersion(String command, String expectedVersionPart) {
		try {
			Process process = new ProcessBuilder(command, "-version").start();
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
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

	/**
	 * Runs a shell command with output displayed directly.
	 */
	private static void runShellCommand(String shellCommand) throws Exception {
		ProcessBuilder builder = new ProcessBuilder("bash", "-c", shellCommand);
		builder.inheritIO();
		Process process = builder.start();
		int exitCode = process.waitFor();
		if (exitCode != 0) {
			throw new RuntimeException("Command failed: " + shellCommand);
		}
	}
}
