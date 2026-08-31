package com.argenx.WebAutomation.EmailUtil;

import java.io.UnsupportedEncodingException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import org.apache.commons.lang3.StringUtils;

import com.argenx.WebAutomation.CrowlerUtil.CrawlerTest;
import com.argenx.WebAutomation.CrowlerUtil.TallyStatusCodes;
import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.utillib.CSVFileOperation;
import com.argenx.WebAutomation.utillib.GetPropertyValues;

/**
 * @author Akhilesh Kumar
 * @since 15/01/2025
 * @implNote This class contains behabiour to send email on smtp
 * 
 **/

public class EmailBySMTP {

	public static void SendMailWithBrokenLinkBrokenImageLink() {

		final String emailIdFrom = "team.automation@avalerehealth.com"; // Sender Email
		final String fromName = "Argenx Automation Team";
		final String username = "AKIA3DH453HBHIXOG3WK"; // SMTP username
		final String password = "BPNcqUwUqojmKn/n/4xfdDu1Yp8svMRa7iDiJwe/LviE"; // SMTP password
		final String host = "email-smtp.us-east-1.amazonaws.com";
		final int port = 587; // Using STARTTLS

		final String emailIdSentTo = GetPropertyValues.getGenericProperty("emailIdTo");
		String env = BaseLib.globalEnvironment;
		String testType = StringUtils.capitalize(BaseLib.testingType);

		// Set SMTP Properties
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", host);
		props.put("mail.smtp.port", String.valueOf(port));
		props.put("mail.smtp.ssl.trust", host);

		// Authenticate SMTP
		Session session;
		try {
			session = Session.getInstance(props, new Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(username, password);
				}
			});
		} catch (Exception e) {
			System.err.println("Error during SMTP authentication: " + e.getMessage());
			return;
		}

		try {
			// Fetch necessary details
			String url = GetPropertyValues.getEnvironmentProperty("testURL");
			String csvDownloadURL = "https://bitbucket.org/closerlook/argenx-web-automation-test/downloads/"
					+ CSVFileOperation.csvFileName;

			Message message = new MimeMessage(session);
			try {
				message.setFrom(new InternetAddress(emailIdFrom, fromName));
			} catch (UnsupportedEncodingException e) {

			}

			// Format Timestamp
			LocalDateTime currentDateTime = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String formattedDateTime = currentDateTime.format(formatter);

			// Set Subject
			String subject = GetPropertyValues.getGenericProperty("emailSubject");
			String updatedSubject = subject + " [" + formattedDateTime + "]";
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailIdSentTo));
			message.setSubject(updatedSubject);

			TallyStatusCodes tallyStatusCode = new TallyStatusCodes();
			int totalURLAndImage = tallyStatusCode.informationalResponses + tallyStatusCode.succussfulResponses
					+ tallyStatusCode.redirectionMessages + tallyStatusCode.clientErrorResponses
					+ tallyStatusCode.serverErrorResponses + tallyStatusCode.unresolvedResponses;
			// Email Body Content
			String emailContent = "<h3>Hi All,</h3>\n" + "<h3>Mg United Web - " + env.toUpperCase() + " " + testType
					+ " Test Automation Report (Links & Images)</h3>\n" + "<b>Test URL:</b> <a href='" + url + "'>"
					+ url + "</a><br><br>" + "<h3>Download the Detailed CSV Report:</h3>\n" + "<a href='"
					+ csvDownloadURL + "'>Click here to download the CSV Report</a><br><br>"
					+ "<h3>Link & Image Test Summary</h3>\n" + "<table border='1'>"
					+ "  <tr><th>Category</th><th>Count</th><th>Description</th></tr>"
					+ "  <tr><td>Total Pages Scanned</td><td>" + CrawlerTest.pages.size()
					+ "</td><td>Total web pages scanned during test execution</td></tr>"
					+ "  <tr><td>Total URLs & Images Tested</td><td>" + totalURLAndImage
					+ "</td><td>Total links and images verified</td></tr>"
					+ "  <tr><td style='color:purple;'>URLs with 100</td><td>" + tallyStatusCode.informationalResponses
					+ "</td><td>Informational responses</td></tr>"
					+ "  <tr><td style='color:green;'>URLs with 200</td><td>" + tallyStatusCode.succussfulResponses
					+ "</td><td>Successful responses</td></tr>" + "  <tr><td style='color:blue;'>URLs with 300</td><td>"
					+ tallyStatusCode.redirectionMessages + "</td><td>Redirection responses</td></tr>"
					+ "  <tr><td style='color:red;'>URLs with 400</td><td>" + tallyStatusCode.clientErrorResponses
					+ "</td><td>Client errors (broken links)</td></tr>"
					+ "  <tr><td style='color:darkred;'>URLs with 500</td><td>" + tallyStatusCode.serverErrorResponses
					+ "</td><td>Server errors</td></tr>" + "  <tr><td style='color:gray;'>Failed to Connect</td><td>"
					+ tallyStatusCode.unresolvedResponses + "</td><td>Timeouts or unreachable URLs</td></tr>"
					+ "</table><br><br>" + "<h3>Thanks & Regards,</h3>\n" + "<b>Team Automation</b>";

			// Add Body to Email
			BodyPart messageBodyPart1 = new MimeBodyPart();
			messageBodyPart1.setContent(emailContent, "text/html");

			// Combine Email Content
			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(messageBodyPart1);
			message.setContent(multipart);

			// Send Email
			Transport.send(message);
			System.out.println("== Email Sent Successfully to " + emailIdSentTo);

		} catch (MessagingException e) {
			System.err.println("Error sending email: " + e.getMessage());
		}
	}
}
