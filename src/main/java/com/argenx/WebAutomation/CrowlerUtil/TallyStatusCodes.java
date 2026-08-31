package com.argenx.WebAutomation.CrowlerUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * Tally's the status code contained in the HashMap url_status_codes Return
 * statements to access the values
 * 
 * @author Jonathan , Akhilesh
 */
public class TallyStatusCodes {

	public int informationalResponses;
	public int succussfulResponses;
	public int redirectionMessages;
	public int clientErrorResponses;
	public int serverErrorResponses;
	public int unresolvedResponses;
	public int totalUrlsTested;

	public TallyStatusCodes() {
		tallyStatusCodes();
	}

	public void tallyStatusCodes() {

		List<Integer> statusCodes = new ArrayList<Integer>(TestLinks_Images.statusCodeCollection);

		for (int statusCode : statusCodes) {

			if (statusCode >= 100 && statusCode < 200) {

				informationalResponses++;
			} else if (statusCode >= 200 && statusCode < 300) {

				succussfulResponses++;
			} else if (statusCode >= 300 && statusCode < 400) {

				redirectionMessages++;
			} else if (statusCode >= 400 && statusCode < 500) {

				clientErrorResponses++;
			} else if (statusCode > 500) {

				serverErrorResponses++;
			} else {

				unresolvedResponses++;
			}
		}

		totalUrlsTested = CrawlerTest.pages.size();
	}

	public int getInformationResponses() {

		return this.informationalResponses;
	}

	public int getSuccessfulResponses() {

		return this.succussfulResponses;
	}

	public int getRedirectionalMessages() {

		return this.redirectionMessages;
	}

	public int getClientErrorResponses() {

		return this.clientErrorResponses;
	}

	public int getServerErrorResponses() {

		return this.serverErrorResponses;
	}

	public int getUnresolvedResponses() {

		return this.unresolvedResponses;
	}

	public int getTotalUrlsTested() {

		return this.totalUrlsTested;
	}

}
