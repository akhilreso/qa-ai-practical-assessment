package com.argenx.WebAutomation.utillib;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;

import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.transfer.MultipleFileUpload;
import com.amazonaws.services.s3.transfer.TransferManager;
import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.seleniumUtils.DetailReport;

/*this

class contains
various utility methods*

@author
TTN**/public class Utility {

	/*
	 * generate the current system date as* per given date format.*
	 * 
	 * @param format
	 * 
	 * @return
	 */
	public static String generateCurrentDate(String format) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
		Date date = new Date();
		return simpleDateFormat.format(date);
	}

	/*
	 * 
	 * generate the current system time as* per given format*
	 * 
	 * @param format
	 * 
	 * @return
	 */
	public static String generateCurrentTime(String format) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
		Date date = new Date();
		return simpleDateFormat.format(date);
	}

	/*
	 * 
	 * gets the current system date+/-
	 * 
	 * variance (in days) as per given date format
	 * 
	 * @param format
	 * 
	 * @param variance
	 * 
	 * @return
	 */

	public static String generateDateWithVarianceInDays(String format, int variance) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
		Date date = new Date();
		date = DateUtils.addDays(date, variance);
		return simpleDateFormat.format(date);
	}

	/*
	 * 
	 * generate random number of given digit*
	 * 
	 * @param digits
	 * 
	 * @return
	 */
	public static String generateRandomNumber(int digits) {
		StringBuffer num = new StringBuffer();
		SecureRandom random = new SecureRandom();
		for (int i = 0; i < digits; i++) {
			num.append(random.nextInt(9));
		}
		return num.toString();
	}

	/*
	 * 
	 * generate random number of given digit and prefix*e.g.PNR123**
	 * 
	 * @param size
	 * 
	 * @param prefix
	 * 
	 * @return
	 */
	public static String generateRandomNumberWithPrefix(String prefix, int size) {
		return prefix + generateRandomNumber(size);
	}

	/*
	 * 
	 * generate random string of given size*
	 * 
	 * @param size
	 * 
	 * @return
	 */
	public static String generateRandomString(int size) {
		StringBuffer num = new StringBuffer();
		SecureRandom random = new SecureRandom();
		for (int i = 0; i < size; i++) {
			num.append((char) (65 + (random.nextInt(100) % 26)));
		}
		return num.toString();
	}

	/*
	 * 
	 * generate random string of given size and prefix*
	 * 
	 * @param size
	 * 
	 * @param prefix
	 * 
	 * @return
	 */
	public static String generateRandomStringWithPrefix(int size, String prefix) {
		return prefix + generateRandomString(size);
	}

	/*
	 * 
	 * generate the time with given variance in hours*
	 * 
	 * @param format
	 * 
	 * @param variance
	 * 
	 * @return
	 */
	public static String generateTimeWithVarianceInHours(String format, int variance) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
		Date date = new Date();
		date = DateUtils.addHours(date, variance);
		return simpleDateFormat.format(date);
	}

	/*
	 * 
	 * generate the time with given variance in minutes*
	 * 
	 * @param format
	 * 
	 * @param variance
	 * 
	 * @return
	 */
	public static String generateTimeWithVarianceInMinutes(String format, int variance) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
		Date date = new Date();
		date = DateUtils.addMinutes(date, variance);
		return simpleDateFormat.format(date);
	}

	/*
	 * 
	 * generates unique string which is based* of current date/time
	 * format"ddMMyyyhhmmssSS"*e.g.22022017052848433**@return
	 */

	public static String generateUniqueString() {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("ddMMyyyhhmmssSS");
		try {
			Thread.sleep(1);
		} catch (InterruptedException e) {

			Thread.currentThread().interrupt();

			logger.info("Error occured during wait" + ", while getting unique string", e);
		}
		Date date = new Date();
		return simpleDateFormat.format(date);
	}

	/*
	 * 
	 * generates unique string with prefix which is based* of current date/time
	 * format"<PNR>ddMMyyyhhmmssSS"*e.g.PNR22022017052848433*
	 * 
	 * @param prefix
	 * 
	 * @return
	 */
	public static String generateUniqueStringWithPrefix(String prefix) {
		return prefix + generateUniqueString();
	}

	/*
	 * 
	 * get the test run duration*
	 * 
	 * @param startDateTime
	 * 
	 * @param endDateTime
	 * 
	 * @return
	 */
	public static String getDuration(Date startDateTime, Date endDateTime) {
		if (endDateTime != null && startDateTime != null) {
			return getDuration(startDateTime.getTime(), endDateTime.getTime());
		} else {
			return "N/A";
		}
	}

	/*
	 * 
	 * get the test run duration*
	 * 
	 * @param startDateTime
	 * 
	 * @param endDateTime
	 * 
	 * @return
	 */
	public static String getDuration(long startDateTime, long endDateTime) {
		long timeDifference = endDateTime - startDateTime;
		long diffSeconds = timeDifference / 1000 % 60;
		long diffMinutes = (timeDifference / (60 * 1000)) % 60;
		long diffHours = timeDifference / (60 * 60 * 1000);
		String diffSecondsString = (diffSeconds < 10) ? "0" + diffSeconds : diffSeconds + "";
		String diffMinutesString = (diffMinutes < 10) ? "0" + diffMinutes : diffMinutes + "";
		String diffHoursString = (diffHours < 10) ? "0" + diffHours : diffHours + "";
		return diffHoursString + ":" + diffMinutesString + ":" + diffSecondsString;
	}

	/*
	 * 
	 * get formated date as given output format and*default input data format
	 * as"dd/MM/yyyy"*with
	 * 
	 * default locale*@param inputDate*@param outputFormat*@return
	 */public static String getFormatedDate(String inputDate, String outputFormat) {
		return getFormatedDate(inputDate, outputFormat, "dd/MM/yyyy");
	}

	/*
	 * 
	 * get formated date as given output format and* input data format with
	 * 
	 * default locale*@param inputDate*@param outputFormat*@param
	 * inputDateFormat*@return
	 */public static String getFormatedDate(String inputDate, String outputFormat, String inputDateFormat) {
		Locale locale = Locale.getDefault();
		return getFormatedDate(inputDate, outputFormat, inputDateFormat, locale);
	}

	/*
	 * 
	 * get formated date as given output format,input* data format and locale*
	 * 
	 * @param inputDate*
	 * 
	 * @param outputFormat*
	 * 
	 * @param inputDateFormat*
	 * 
	 * @param locale*@return
	 */public static String getFormatedDate(String inputDate, String outputFormat, String inputDateFormat,
			Locale locale) {

		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(inputDateFormat, locale);
		Date dateObj = null;
		try {
			dateObj = simpleDateFormat.parse(inputDate);
		} catch (ParseException e) {
			logger.info("Error while parsing input date: " + inputDate);
		}
		simpleDateFormat = new SimpleDateFormat(outputFormat);
		return simpleDateFormat.format(dateObj);
	}

	/*
	 * 
	 * match the value with given regEx pattern*
	 * 
	 * @param value*
	 * 
	 * @param patternString*@return
	 */static Pattern pattern;

	public static boolean regExMatcher(String value, String patternString) throws Exception {
		try {
			pattern = Pattern.compile(patternString);
		} catch (NullPointerException e) {
			throw new Exception(e.getClass().getName() + " -> Invalid patteren \"" + patternString + "\"", e);
		}
		Matcher matcher = pattern.matcher(value);

		return matcher.matches();
	}

	/*
	 * 
	 * get formated object repository for given property name and*parameters*
	 * 
	 * @param params*@return
	 */public static String[] getFormatedOR(WebElement element, Object... params) {

		String locatorTypeAndlocatorValue = element.toString();
		String locatorType = "";
		String locatorValue = "";
		int stringLength = 0;

		if (locatorTypeAndlocatorValue.contains("By.")) {
			locatorType = locatorTypeAndlocatorValue.split("By.")[1].split(":")[0].trim();
			stringLength = locatorTypeAndlocatorValue.split("By.")[1].split(":")[1].trim().length();
			locatorValue = locatorTypeAndlocatorValue.split("By.")[1].split(":")[1].trim().substring(0,
					stringLength - 1);

		} else if (locatorTypeAndlocatorValue.contains("->")) {
			locatorType = locatorTypeAndlocatorValue.split("->")[1].split(":")[0].trim();
			stringLength = locatorTypeAndlocatorValue.split("->")[1].split(":")[1].trim().length();
			locatorValue = locatorTypeAndlocatorValue.split("->")[1].split(":")[1].trim().substring(0,
					stringLength - 1);
		}

		String formatedORPropertyValue = MessageFormat.format(locatorType + "~" + locatorValue, params);

		return formatedORPropertyValue.split("~");
	}

	public static void dumpReportInS3(String ReportLocation) {
		logger.info("Initial Writing " + ReportLocation + " to S3");

		String accessKey = GetPropertyValues.getGenericProperty("s3.access.key");
		String secretAccessKey = GetPropertyValues.getGenericProperty("s3.secret.access.key");
		String bucketName = GetPropertyValues.getGenericProperty("s3.bucket.name");

		BasicAWSCredentials credentials = new BasicAWSCredentials(accessKey, secretAccessKey);

		// create a client connection based on credentials
		AmazonS3 s3client = new AmazonS3Client(credentials);

		/*
		 * AmazonS3 s3Client = AmazonS3ClientBuilder.standard() .withCredentials(new
		 * AWSStaticCredentialsProvider(credentials)).build();
		 */
		String ReportName = GlobalVariables.REPORT_NAME.split("-")[0];
		String dateIntermediate = GlobalVariables.REPORT_NAME.split(",")[0];
		String day = dateIntermediate.split("-")[1];
		String month = dateIntermediate.split("-")[2];
		String year = dateIntermediate.split("-")[3];
		String ReportDate = day + "-" + month + "-" + year;
		String S3ReportPath = ReportName + "/" + ReportDate + "/" + ReportName + "-" + ReportDate + ".html";

		// Below code to upload single file
		logger.info("Writing Report " + GlobalVariables.REPORT_NAME + " to S3");
		logger.info("Report Path : " + GlobalVariables.REPORT_PATH);
		try {
			s3client.putObject(new PutObjectRequest(bucketName, S3ReportPath, new File(GlobalVariables.REPORT_PATH)));

			logger.info("Writing Screenshots " + ReportLocation + " to S3");
			S3ReportPath = ReportName + "/" + ReportDate + "/";
			logger.info(">>>>>>>>>> S3 screenshot location" + S3ReportPath + " <<<<<<<<<<");
			logger.info(">>>>>>>>>> Bucket Name" + bucketName + " <<<<<<<<<<");

			TransferManager tm = new TransferManager(s3client);
			MultipleFileUpload upload = tm.uploadDirectory(bucketName, S3ReportPath, new File(ReportLocation), true);

			upload.waitForCompletion();

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			logger.info("Exception");
		} catch (Exception e) {

			logger.info("Exception");
		}
	}/*
		 * 
		 * Email configured Method
		 */

	public static void SendMail() {
		final String emailIdFrom = GetPropertyValues.getGenericProperty("emailIdFrom");
		final String passwordFrom = GetPropertyValues.getGenericProperty("passwordFrom");
		String emailIdSentTo = GetPropertyValues.getGenericProperty("emailIdTo");
		String rpLaunchURL = GetPropertyValues.getGenericProperty("rpLaunchURL");
		String env = BaseLib.globalEnvironment;
		String testype = BaseLib.testingType;
		// System.out.println("Testing type is" +testingType);
		String fileZipPath = DetailReport.getReportLocation();
		Properties props = new Properties();
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.socketFactory.port", "465");
		props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.port", "465");
		props.put("mail.smtp.ssl.checkserveridentity", true);

		Session session = null;
		try {
			session = Session.getDefaultInstance(props, new javax.mail.Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(emailIdFrom, passwordFrom);
				}
			});
		} catch (Exception e) {
			logger.info(e);
		}

		try {
			String ScreenAttached = "";
			String url = GetPropertyValues.getEnvironmentProperty("testURL");
			;

//				ScreenAttached = "[With ScreenShot of " + GetPropertyValues.getGenericProperty("snapshotLevel").toUpperCase()
//						+ "Steps].";
			Message message = new MimeMessage(session);

			message.setFrom(new InternetAddress(emailIdFrom));

			LocalDateTime currentDateTime = LocalDateTime.now();

			// Format current date and time
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
			String formattedDateTime = currentDateTime.format(formatter);

			String subject = GetPropertyValues.getGenericProperty("emailSubject");
			// Append current date and time to the existing subject
			String updatedSubject = subject + " [" + formattedDateTime + "]";

			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailIdSentTo));
			message.setSubject(updatedSubject);

			BodyPart messageBodyPart1 = new MimeBodyPart();
			// Set the body of email
			int pass = 0, warning = 0, skip = 0, fail = 0, error = 0;

			for (String value : GlobalVariables.TEST_RESULT_COUNT) {
				if (value.equalsIgnoreCase("pass"))
					pass++;
				if (value.equalsIgnoreCase("warning"))
					warning++;
				if (value.equalsIgnoreCase("skip"))
					skip++;
				if (value.equalsIgnoreCase("fail"))
					fail++;
				if (value.equalsIgnoreCase("error"))
					error++;
			}
			messageBodyPart1.setContent("" + "<h3>Hi,</h3>\n\n" + "\n\n" + "<h3>This is a MSGA-Web" + " " + env + " "
					+ testype + " " + "Test Automation Execution Report" + ScreenAttached + "</h3> \r\n" + "\r\n"
					+ "\r\n"

					+ "URL - " + url + "<BR><BR>" + "RP Launch URL - " + rpLaunchURL + "<BR><BR>" + "<!DOCTYPE html>\n"
					+ "<html>\n" + "<head>\n" + "<style>\n" + "table { width:30%;	}\n"
					+ "table, th, td { border: 1px solid black;  border-collapse: collapse;}\n"
					+ "td { padding: 2px;  text-align: left;}" + "th {padding: 2px;  text-align: center;}\n"
					+ "tablet01 tr:nth-child(even) {background-color: eee;}\n"
					+ "tablet01 tr:nth-child(odd) {background-color: fff;}\n"
					+ "tablet01 th {background-color: lightblue; color: black;}\n" + "</style>\n" + "</head>\n"
					+ "<body>\n" + "<h3>AUTOMATION EXECUTION</h3>\n" + "<table id=\"t01\">\n" + "  <tr>\n"
					+ "    <th colspan=\"2\">TEST EXECUTION SUMMARY</th>\n" + "   </tr>\n" + "  <tr>\n"
					+ "    <td><style=\"color:black;\">TOTAL TEST-SCRIPTS : </td>\n" + "    <td>"
					+ GlobalVariables.TEST_RESULT_COUNT.size() + "</td>\n" + "   </tr>\n" + "  <tr>\n"
					+ "    <td style=\"color:green;\">PASS :</td>\n" + "    <td style=\"color:green;\">" + pass
					+ "</td>\n" + "  </tr>\n" + "  <tr>\n" + "    <td style=\"color:red;\">FAIL :</td>\n"
					+ "    <td style=\"color:red;\">" + fail + "</td>\n" + "  </tr>\n" + "  \n" + "  <tr>\n"
					+ "    <td style=\"color:orange;\">WARNING : </td>\n" + "    <td style=\"color:orange;\">" + warning
					+ "</td>\n" + "  </tr>\n" + "   <tr>\n" + "    <td style=\"color:gray;\">SKIP : </td>\n"
					+ "    <td style=\"color:gray;\">" + skip + "</td>\n" + "  </tr>\n" + "   <tr>\n"
					+ "    <td style=\"color:Tomato;\">ERROR : </td>\n" + "    <td style=\"color:Tomato;\">" + error
					+ "</td>\n" + "  </tr>\n" + "</table>\n" + "</body>\n" + "</html>\n" + "<BR>"
					/// + "Thanks!!",
					+ "<h3>Please refer to the attached report for execution details and Kindly read the instructions given below to Analyze Report.</h3>"
					+ " 1) Do Unzip the attached file" + "<BR><BR>"
					// + " 2) Here you will find the 'ExtentReport.zip' file."+ "<BR>"
					+ "Thanks!!", "text/html");

			MimeBodyPart messageBodyPart2 = new MimeBodyPart();
			ZipDir.zip(fileZipPath);
//				logger.info("== Successfully Zip == " + fileZipPath);
			String filename = fileZipPath + ".zip";

			DataSource source = new FileDataSource(filename);
			messageBodyPart2.setDataHandler(new DataHandler(source));
			messageBodyPart2.setFileName("ExtentReport.zip");
			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(messageBodyPart2);
			multipart.addBodyPart(messageBodyPart1);
			message.setContent(multipart);
			Transport.send(message);
			System.out.println("== Email Sent Successfully to");
			logger.info("== Email Sent Successfully to ==" + emailIdSentTo);

		} catch (MessagingException e) {
			throw new RuntimeException(e);
		}
	}

	/** @throws InterruptedException */

	public static void SendMailWithAttachment() {
		final String emailIdFrom = GetPropertyValues.getGenericProperty("emailIdFrom");
		final String passwordFrom = GetPropertyValues.getGenericProperty("passwordFrom");
		String emailIdSentTo = GetPropertyValues.getGenericProperty("emailIdTo");

		String fileZipPath = DetailReport.getReportLocation();
		Properties props = new Properties();
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.socketFactory.port", "465");
		props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.port", "465");
		props.put("mail.smtp.ssl.checkserveridentity", true);

		Session session = null;
		try {
			session = Session.getDefaultInstance(props, new javax.mail.Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(emailIdFrom, passwordFrom);
				}
			});
		} catch (Exception e) {
			logger.info(e);
		}

		try {
			String ScreenAttached = "";
			String url = GetPropertyValues.getEnvironmentProperty("testURL");
			;

			System.out.println("== Email Sent Successfully to");
			ScreenAttached = "[With ScreenShot of "
					+ GetPropertyValues.getGenericProperty("snapshotLevel").toUpperCase() + "Steps].";
			Message message = new MimeMessage(session);

			message.setFrom(new InternetAddress(emailIdFrom));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailIdSentTo));
			message.setSubject(GetPropertyValues.getGenericProperty("emailSubject"));

			BodyPart messageBodyPart1 = new MimeBodyPart();
			// Set the body of email
			int pass = 0, warning = 0, skip = 0, fail = 0, error = 0;

			for (String value : GlobalVariables.TEST_RESULT_COUNT) {
				if (value.equalsIgnoreCase("pass"))
					pass++;
				if (value.equalsIgnoreCase("warning"))
					warning++;
				if (value.equalsIgnoreCase("skip"))
					skip++;
				if (value.equalsIgnoreCase("fail"))
					fail++;
				if (value.equalsIgnoreCase("error"))
					error++;
			}
			messageBodyPart1.setContent("" + "<h3>Hi,</h3>\n\n" + "\n\n"
					+ "<h3>This is an Auto-generated Email by Test Automation containing Report" + ScreenAttached
					+ "</h3> \r\n" + "\r\n" + "\r\n" + "URL - " + url + "<BR><BR>" + "<!DOCTYPE html>\n" + "<html>\n"
					+ "<head>\n" + "<style>\n" + "table { width:30%;	}\n"
					+ "table, th, td { border: 1px solid black;  border-collapse: collapse;}\n"
					+ "td { padding: 2px;  text-align: left;}" + "th {padding: 2px;  text-align: center;}\n"
					+ "tablet01 tr:nth-child(even) {background-color: eee;}\n"
					+ "tablet01 tr:nth-child(odd) {background-color: fff;}\n"
					+ "tablet01 th {background-color: lightblue; color: black;}\n" + "</style>\n" + "</head>\n"
					+ "<body>\n" + "<h3>AUTOMATION EXECUTION</h3>\n" + "<table id=\"t01\">\n" + "  <tr>\n"
					+ "    <th colspan=\"2\">TEST EXECUTION SUMMARY</th>\n" + "   </tr>\n" + "  <tr>\n"
					+ "    <td><style=\"color:black;\">TOTAL TEST-CASES : </td>\n" + "    <td>"
					+ GlobalVariables.TEST_RESULT_COUNT.size() + "</td>\n" + "   </tr>\n" + "  <tr>\n"
					+ "    <td style=\"color:green;\">PASS :</td>\n" + "    <td style=\"color:green;\">" + pass
					+ "</td>\n" + "  </tr>\n" + "  <tr>\n" + "    <td style=\"color:red;\">FAIL :</td>\n"
					+ "    <td style=\"color:red;\">" + fail + "</td>\n" + "  </tr>\n" + "  \n" + "  <tr>\n"
					+ "    <td style=\"color:orange;\">WARNING : </td>\n" + "    <td style=\"color:orange;\">" + warning
					+ "</td>\n" + "  </tr>\n" + "   <tr>\n" + "    <td style=\"color:gray;\">SKIP : </td>\n"
					+ "    <td style=\"color:gray;\">" + skip + "</td>\n" + "  </tr>\n" + "   <tr>\n"
					+ "    <td style=\"color:Tomato;\">ERROR : </td>\n" + "    <td style=\"color:Tomato;\">" + error
					+ "</td>\n" + "  </tr>\n" + "</table>\n" + "</body>\n" + "</html>\n" + "<BR>"
					+ "<h3>Please refer to the attached report for execution details and Kindly read the instructions given below to Analyze Report.</h3>"
					+ " 1) Do Unzip the attached file" + "<BR>"
					+ " 2) Here you will find the 'ExtentReport_--,___browserName.html' file." + "<BR><BR>" + "<BR>"
					+ "<BR><BR>" + "<BR><BR>" + "Thanks!!", "text/html");

			MimeBodyPart messageBodyPart2 = new MimeBodyPart();
			ZipDir.zip(fileZipPath);
			logger.info("== Successfully Zip == " + fileZipPath);
			String filename = fileZipPath + ".zip";

			DataSource source = new FileDataSource(filename);
			messageBodyPart2.setDataHandler(new DataHandler(source));
			messageBodyPart2.setFileName(filename);
			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(messageBodyPart2);
			multipart.addBodyPart(messageBodyPart1);
			message.setContent(multipart);
			Transport.send(message);

			logger.info("== Email Sent Successfully to ==" + emailIdSentTo);

		} catch (MessagingException e) {
			throw new RuntimeException(e);
		}
	}

	public static void SendMailWithReport() {

	    final String emailIdFrom = "team.automation@avalerehealth.com"; // Your email
	    final String fromName = "Team Automation";
	    final String username = "AKIA3DH453HBHIXOG3WK"; // SMTP username
	    final String password = "BPNcqUwUqojmKn/n/4xfdDu1Yp8svMRa7iDiJwe/LviE"; // SMTP password
	    final String host = "email-smtp.us-east-1.amazonaws.com";
	    final int port = 587; // Using STARTTLS

	    final String emailIdSentTo = GetPropertyValues.getGenericProperty("emailIdTo");
	    String env = BaseLib.globalEnvironment;
	    String testype = StringUtils.capitalize(BaseLib.testingType);
	    String bitbuketPipeLine = BaseLib.ENVVarialbe;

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
	        String url = GetPropertyValues.getEnvironmentProperty("testURL");
	        String csvDownloadURL = "https://bitbucket.org/closerlook/argenx-web-automation-test/downloads/" + "";

	        Message message = new MimeMessage(session);
	        message.setFrom(new InternetAddress(emailIdFrom));

	        LocalDateTime currentDateTime = LocalDateTime.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
	        String formattedDateTime = currentDateTime.format(formatter);

	        String subject = GetPropertyValues.getGenericProperty("emailSubject");
	        String updatedSubject = subject + " [" + formattedDateTime + "]";

	        try {
	            message.setFrom(new InternetAddress(emailIdFrom, fromName));
	        } catch (UnsupportedEncodingException e) {
	            e.printStackTrace();
	        }

	        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailIdSentTo));
	        message.setSubject(updatedSubject);

	        BodyPart messageBodyPart1 = new MimeBodyPart();

	        // Web Crawling Summary
//	        int totalURLsTested = CheckBrokenImageAndLink.totalURLsTested;
//	        Map<Integer, Integer> responseCodeCount = CheckBrokenImageAndLink.responseCodeCount;
//
//	        // Email Body Content
//	        messageBodyPart1.setContent(
//	            "<h3>Hi All,</h3>\n"
//	            + "<h3>This is an Argenx-Web " + env + " " + testype + " Test Automation Execution Report</h3>\n"
//	            + "<b>Test URL:</b> <a href='" + url + "'>" + url + "</a><br><br>"
//	            + "<h3>Download the Detailed CSV Report:</h3>\n"
//	            + "<a href='" + csvDownloadURL + "'>Click here to download the CSV Report</a><br><br>"
//	            + "<h3>Link Test Summary</h3>\n"
//	            + "<table border='1'>"
//	            + "  <tr><th>Category</th><th>Count</th><th>Description</th></tr>"
//	            + "  <tr><td>Total URLs Tested</td><td>" + totalURLsTested + "</td><td>Total links verified</td></tr>"
//	            + "  <tr><td style='color:green;'>URLs with 200</td><td>" + responseCodeCount.getOrDefault(200, 0) + "</td><td>Successful responses</td></tr>"
//	            + "  <tr><td style='color:blue;'>URLs with 300</td><td>" + responseCodeCount.getOrDefault(300, 0) + "</td><td>Redirection responses</td></tr>"
//	            + "  <tr><td style='color:red;'>URLs with 400</td><td>" + responseCodeCount.getOrDefault(400, 0) + "</td><td>Client errors (broken links)</td></tr>"
//	            + "  <tr><td style='color:darkred;'>URLs with 500</td><td>" + responseCodeCount.getOrDefault(500, 0) + "</td><td>Server errors</td></tr>"
//	            + "  <tr><td style='color:gray;'>Failed to Connect</td><td>" + responseCodeCount.getOrDefault(0, 0) + "</td><td>Timeouts or unreachable URLs</td></tr>"
//	            + "</table><br><br>"
//	            + "<h3>Thanks & Regards,</h3>\n"
//	            + "<b>Team Automation</b>", "text/html");

	        // Combine Email Content
	        Multipart multipart = new MimeMultipart();
	        multipart.addBodyPart(messageBodyPart1);
	        message.setContent(multipart);

	        // Send Email
	        Transport.send(message);
	        System.out.println("== Email Sent Successfully to " + emailIdSentTo);
	        logger.info("== Email Sent Successfully to ==" + emailIdSentTo);

	    } catch (MessagingException e) {
	        throw new RuntimeException(e);
	    }
	}




	private static Logger logger = Logger.getLogger(Utility.class.getName());

}