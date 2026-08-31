/**
 * 
 */
package com.argenx.WebAutomation.EmailUtil;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

/**
 * 
 **
 */
public class EmailSendforOutLook {

	public static void main(String[] args) {
		// SMTP Configuration
		// akhilesh.x.kumar
		final String fromEmail = "team.automation@avalerehealth.com"; // Your email
		final String fromName = "Team Automation";
		final String username = "AKIA3DH453HBHIXOG3WK"; // SMTP username
		final String password = "BPNcqUwUqojmKn/n/4xfdDu1Yp8svMRa7iDiJwe/LviE"; // SMTP password
		final String host = "email-smtp.us-east-1.amazonaws.com";
		final int port = 587; // Using STARTTLS

		// Receiver Email
		final String toEmail = "akhilesh.x.kumar@avalerehealth.com";
		// Set Properties
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", host);
		props.put("mail.smtp.port", String.valueOf(port));
		props.put("mail.smtp.ssl.trust", host);

		// Authenticate
		Session session = Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});

		try {
			// Create MimeMessage
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(fromEmail, fromName));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
			message.setSubject("Test Email from Java");
			String emailBody = "Hi Scott, Jonathon,\n\n" + "This is just a test email to check the email by new details setup.\n"
					+ "Please ignore this email.\n\n" + "Thanks & Regards,\n" + "Akhilesh \n" + "QA Team";

			message.setText(emailBody);

			// Send email
			Transport.send(message);
			System.out.println("Email sent successfully!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}