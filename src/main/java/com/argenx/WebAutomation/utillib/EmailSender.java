/**
 * 
 */
package com.argenx.WebAutomation.utillib;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;

/**
 * @author Akhilesh Kumar
 *
 */
public class EmailSender {
    private static final Logger logger = LogManager.getLogger(EmailSender.class);
    
    public static void sendEmail(String recipientEmail, String subject, String content) throws IOException {
    	String SENDGRID_API_KEY  =GetPropertyValues.getPropertyValues("HealthCheck_config.properties", "sendgrid.api.key");
    	String sender_email  =GetPropertyValues.getPropertyValues("HealthCheck_config.properties", "sender.email");
    	Email from = new Email(sender_email); // Replace with the sender's email address
        Email to = new Email(recipientEmail);
        Content emailContent = new Content("text/plain", content);
        Mail mail = new Mail(from, subject, to, emailContent);

        SendGrid sg = new SendGrid(SENDGRID_API_KEY);
        Request request = new Request();

        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());
            Response response = sg.api(request);

            if (response.getStatusCode() >= 200 && response.getStatusCode() < 300) {
                logger.info("Email sent successfully.");
            } else {
                logger.error("Failed to send email. Response: {}", response.getBody());
            }
        } catch (IOException ex) {
            logger.error("Failed to send email. Exception: {}", ex.getMessage());
        }
    }

   
}