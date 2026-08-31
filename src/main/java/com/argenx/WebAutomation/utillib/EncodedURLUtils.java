/**
 * 
 */
package com.argenx.WebAutomation.utillib;

import java.net.URLEncoder;

import com.argenx.WebAutomation.base.BaseLib;

/**
 * @author Akhilesh Kumarr
 * @since 08/08/2023
 * @implNote This class use to encriptand combined protected url 
 *
 */
public class EncodedURLUtils {
	static String finalUrl=null;
	static String afterDoubleSlash=null;
	
	
	/**
	 * @author Akhilesh Kumar
	 * @since 08/08/2023
	 * @implNote This class use to encriptand combined protected url 
	 * 
	 */

	public static String encodedURL() {
		String username = GetPropertyValues.getEnvironmentProperty("username");
		String password = GetPropertyValues.getEnvironmentProperty("password");
		String url = GetPropertyValues.getEnvironmentProperty("testURL");

		int index = url.indexOf("//");
		if (index != -1) {
			afterDoubleSlash = url.substring(index + 2);
		}
		try {
			
			String encodedPassword = URLEncoder.encode(password, "UTF-8");

			// Create the final URL with the encoded components
			finalUrl = "https://" + username + ":" + encodedPassword + "@" + afterDoubleSlash;

			System.out.println("Encoded URL gggggggggggg: " + finalUrl);
		} catch (Exception e) {

		}
		
		if(BaseLib.globalEnvironment.equalsIgnoreCase("Prod")|| BaseLib.globalEnvironment.equalsIgnoreCase("staging")) {
            return url;
        }
		return finalUrl;

	}
}