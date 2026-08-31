/**
 * 
 */
package com.argenx.WebAutomation.BrowserStackUtils;

import com.browserstack.local.Local;

import java.util.HashMap;

public class BrowserStackLocalManager {
	private static Local bsLocal;

	public static void start() throws Exception {
		bsLocal = new Local();
		HashMap<String, String> options = new HashMap<>();
		options.put("key", "R5ARf9zVjzKGMHWUCmDp");
		bsLocal.start(options);
		System.out.println("BrowserStack Local started");
	}

	public static void stop() throws Exception {
		if (bsLocal != null && bsLocal.isRunning()) {
			bsLocal.stop();
			System.out.println("BrowserStack Local stopped");
		}
	}
}
