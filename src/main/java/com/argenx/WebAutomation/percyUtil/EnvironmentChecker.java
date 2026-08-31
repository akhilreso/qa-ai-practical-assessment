package com.argenx.WebAutomation.percyUtil;

public class EnvironmentChecker {

	/**
	 * Detects if the code is running on Bitbucket Pipelines or a local machine.
	 *
	 * @return A string representing the execution environment.
	 */
	public static String detectExecutionEnvironment() {
		String os = System.getProperty("os" + ".name").toLowerCase();
		boolean isBitbucketPipeline = System.getenv("CI") != null;

		if (isBitbucketPipeline) {
			return "Bitbucket Pipeline";
		} else if (os.contains("win")) {
			return "Local Windows Machine";
		} else if (os.contains("mac")) {
			return "Local Mac Machine";
		} else if (os.contains("nix") || os.contains("nux") || os.contains("linux")) {
			return "Local Linux Machine";
		} else {
			return "Unknown Environment";
		}
	}

}
