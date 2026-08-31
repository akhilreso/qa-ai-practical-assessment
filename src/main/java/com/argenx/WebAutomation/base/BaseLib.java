package com.argenx.WebAutomation.base;

import com.argenx.WebAutomation.EmailUtil.EmailBySMTP;
import com.argenx.WebAutomation.seleniumUtils.DetailReport;
import com.argenx.WebAutomation.seleniumUtils.FrameworkException;
import com.argenx.WebAutomation.seleniumUtils.ThreadManager;
import com.argenx.WebAutomation.seleniumUtils.WaitStatementLib;
import com.argenx.WebAutomation.utillib.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.apache.log4j.PropertyConfigurator;
import org.json.JSONObject;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.Objects;
import java.util.Properties;

public  class BaseLib {
	private String isEmailSend = "";
	protected static ThreadLocal<ExtentTest> testLevelLogger = new ThreadLocal<>();
	protected static ThreadLocal<ExtentTest> classLevelLogger = new ThreadLocal<>();
	protected static ThreadLocal<ExtentTest> methodLevelLogger = new ThreadLocal<>();
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<>();
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static ThreadLocal<SelfHealingDriver> selfHealingDriver = new ThreadLocal<>();

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static ThreadLocal<WebDriver> activeDriver = new ThreadLocal<>();

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static ThreadLocal<Integer> testLinkID = new ThreadLocal<>();

	protected static Logger logger = LoggerFactory.getLogger(BaseLib.class);
	public static ExtentHtmlReporter htmlReporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	public static Logger log;
	public static Properties properties;
	public static String ENVVarialbe;
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static String OS = System.getProperty("os.name");
	public static String URL;
	public static String testURL;
	public static String packageName;
	public static String isBrowserStack;
	public static String platform;
	public static String browserVersion;
	public static String isHeadless;
	public String device;
	public static String deviceName;
	public  String usernamse;
	public  String password;
	public  String testcaseName;

	public static String headless;

	public static SelfHealingDriver driver2;

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public synchronized static WebDriver getActiveDriver() {
		return activeDriver.get();
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public synchronized static void setActiveDriver(WebDriver driver1) {

		activeDriver.set(driver1);
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public synchronized static void setHealingDriver(SelfHealingDriver Driver) {
		selfHealingDriver.set(Driver);
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public synchronized static SelfHealingDriver getHealingDriver() {
		return selfHealingDriver.get();
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static ThreadLocal<ExtentTest> getTestLevelLogger() {
		return testLevelLogger;
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static void setTestLevelLogger(ThreadLocal<ExtentTest> testLevelLogger) {
		BaseLib.testLevelLogger = testLevelLogger;
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static ThreadLocal<ExtentTest> getClassLevelLogger() {
		return classLevelLogger;
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static void setClassLevelLogger(ThreadLocal<ExtentTest> classLevelLogger) {
		BaseLib.classLevelLogger = classLevelLogger;
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static ThreadLocal<ExtentTest> getMethodLevelLogger() {
		return methodLevelLogger;
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public static void setMethodLevelLogger(ThreadLocal<ExtentTest> methodLevelLogger) {
		BaseLib.methodLevelLogger = methodLevelLogger;
	}

	public static String globalEnvironment;
	public static String testingType;

	@Parameters({ "Environment", "browser", "EmailSend", "isBrowserStack", "RunInHeadless" })
	@BeforeSuite(groups = { "sanity", "regression" })
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void beforeSuite(String environment, String browser, String emailSend, ITestContext context,
			String isBrowserStack, String RunInHeadless) throws FrameworkException, IOException, InterruptedException {


		InetAddress inetAddress = InetAddress.getLocalHost();
		// Print the hostname (PC name)
		String pcName = inetAddress.getHostName();
		logger.info("PC Name: " + pcName);
		// testingType=TestingType;
		isEmailSend = emailSend;
		BaseLib.isBrowserStack = isBrowserStack;
		headless = RunInHeadless;

		try {
			PropertyConfigurator.configure(GlobalVariables.getPropertiesPath() + GlobalVariables.LOG4J_FILE_NAME);
		} catch (IOException e1) {

			logger.info("Exception caught" + e1.getMessage());
		}
		logger.info(">>>>>>>>>> Starts of " + "BeforeSuite" + " <<<<<<<<<<");
		GlobalVariables.RESULT_BASE_LOCATION = Utility.generateUniqueString();
		try {
			detailReport = new DetailReport(GlobalVariables.RESULT_BASE_LOCATION);
			ThreadManager.setDetailReport(detailReport);
			extent = ExtentManager.getReporter(browser, environment, context.getCurrentXmlTest().getSuite().getName());

			properties = PropertyReader.setup_properties();
			String jirastatus = properties.getProperty("jira_status");
			logger.info("The status of jira is " + jirastatus);
		} catch (Exception e) {
			logger.info("------Error------" + e.getMessage());
		}

		logger.info("Inside Before Suite");
	}

	public static ExtentTest parentTest = null;

	@Parameters({ "Environment", "browser", "testingType", "Platform", "BrowserVersion" })
	@BeforeTest(groups = { "sanity", "regression" })
	public void preTestCondition(String environment, String browser, String testtype, ITestContext testContext,
			String platform, String browserVersion) {
		logger.info(">>>>>>>>>> Starts of " + "BeforeTest" + " <<<<<<<<<<");
		
		globalEnvironment = environment;
		BaseLib.testingType = testtype;
		BaseLib.platform = platform;
		BaseLib.browserVersion = browserVersion;
		new GetPropertyValues();
		URL = GetPropertyValues.getEnvironmentProperty("testURL");
		usernamse = GetPropertyValues.getEnvironmentProperty("username");
		password = GetPropertyValues.getEnvironmentProperty("password");

		// URL=EncodedURLUtils.encodedURL();
		// parentTest = extent.createTest(packageName);

		logger.info(">>>>>>>>>> Ends of " + "BeforeTest" + " <<<<<<<<<<");
	}

	public static ExtentTest testLevel = null;

	@Parameters({ "browser" })

	@BeforeClass(alwaysRun = true, groups = { "sanity", "regression" })
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void beforeClass(String browser) throws Exception {
		logger.info(">>>>>>>>>> Start of " + "BeforeClass" + " <<<<<<<<<<");
		String className = getClass().getSimpleName();

		if (parentTest == null || !parentTest.getModel().getName().equals(className)) {

			parentTest = extent.createTest(className + "_" + browser.toUpperCase());
			getTestLevelLogger().set(parentTest);
			testLevel = parentTest.createNode(
					"<b>" + "<font color=" + "blue>" + className + "_" + browser.toUpperCase() + "</font>" + "</b >");

			getClassLevelLogger().set(testLevel);

		}

		logger.info(">>>>>>>>>> Ends of " + "BeforeClass" + " <<<<<<<<<<");
	}

	@AfterClass(alwaysRun = true, groups = { "sanity", "regression" })
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void afterClass() throws Exception {
		logger.info(">>>>>>>>>> Start of " + "AfterClass" + " <<<<<<<<<<");
		// MyScreenRecorder.stopRecording();

	}

	@Parameters({ "browser" })
	@BeforeMethod(groups = { "sanity", "regression" })

	public void preReportSetUp(String browser, Method method, ITestContext testContext) {
		device = browser;
		BaseLib.deviceName=browser;
		
		testcaseName = method.getName().toString();
		String testName = method.getName();
		String browserRequired = TestHelper.isBrowserRequired(testName);

		if (Boolean.parseBoolean(browserRequired)) {

			String username = GetPropertyValues.getEnvironmentProperty("username");
			String password = GetPropertyValues.getEnvironmentProperty("password");
			boolean healthCheck = true;

//			healthCheck = HealthCheckUtils.checkUrlHealth(URL);
//			Assert.assertTrue(healthCheck, "[SYSTEM HEALTH CHECK] : WEB URL- " + URL + " IS Down.");
//			logger.info("[SYSTEM HEALTH CHECK] : Web URL IS UP and Running.");

			logger.info(">>>>>>>>>> Starts of " + "TC_" + method.getName().split("_")[0] + " <<<<<<<<<<");
			browser = browser.toUpperCase();
			String methodName = browser.toUpperCase() + "_" + method.getName() + "_" + browser;
			try {
				if (BaseLib.isBrowserStack.equalsIgnoreCase("true")) {
					setActiveDriver(new BrowserFactory().getBrowserRemote(browser, methodName));
					WaitStatementLib.implicitWaitForSeconds(getActiveDriver(), 30);
					getActiveDriver().manage().window().maximize();
					getActiveDriver().navigate().to(URL);

				} else {
					setActiveDriver(new BrowserFactory().getBrowser(browser, methodName));
					WaitStatementLib.implicitWaitForSeconds(getActiveDriver(), 30);
					getActiveDriver().manage().window().maximize();
					getActiveDriver().navigate().to(URL);

				}
			} catch (Exception e) {

				logger.info("Exception caught" + e.getMessage());
			}
			Reporter.log("(" + testContext.getName() + ") " + "Navigating to URL in " + browser + " : " + URL, true);
			WaitStatementLib.implicitWaitForSeconds(getActiveDriver(), 30);
			softAssert = new SoftAssert();
			ThreadManager.setSoftAssert(softAssert);
			detailReport = new DetailReport(GlobalVariables.RESULT_BASE_LOCATION);
			ThreadManager.setDetailReport(detailReport);
			detailReport.setTestId("TC_" + method.getName().split("_")[0] + browser.toUpperCase());
			detailReport.setStepCounter(1);

		} else {

			detailReport = new DetailReport(GlobalVariables.RESULT_BASE_LOCATION);
			ThreadManager.setDetailReport(detailReport);
			detailReport.setTestId("TC_" + method.getName().split("_")[0] + "No Browser");
			detailReport.setStepCounter(1);

		}
	}

	@AfterMethod(groups = { "sanity", "regression" })
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void reportClosure(ITestResult result, Method method) {
		logger.info(">>>>>>>>>> Start of @AfterMethod <<<<<<<<<<");

		// To Update result In BrowserStack
		if (isBrowserStack.equalsIgnoreCase("true")) {

			try {
				// Update session status based on the test result
				final JavascriptExecutor jse = (JavascriptExecutor) getActiveDriver();
				String status = result.isSuccess() ? "passed" : "failed";
				String reason = result.isSuccess() ? "All assertions passed" : result.getThrowable().getMessage();

				JSONObject executorObject = new JSONObject();
				JSONObject argumentsObject = new JSONObject();
				argumentsObject.put("status", status);
				argumentsObject.put("reason", reason);
				executorObject.put("action", "setSessionStatus");
				executorObject.put("arguments", argumentsObject);
				jse.executeScript(String.format("browserstack_executor: %s", executorObject));
			} catch (Exception e) {
				System.err.println("Error updating BrowserStack session status: " + e.getMessage());
			}

		}

		// To update extent report

		if (Objects.nonNull(getActiveDriver())) {

			if (result.getStatus() == ITestResult.FAILURE) {

				String scrBase64 = null;

				scrBase64 = ((TakesScreenshot) BaseLib.getActiveDriver()).getScreenshotAs(OutputType.BASE64);

				// convert the BASE64 to File type
				File file = OutputType.FILE.convertFromBase64Png(scrBase64);

				SendScreenshot.log(file, "Failed Screenshot");
				getTestLogger().log(Status.FAIL,
						MarkupHelper.createLabel(result.getName() + " - Test Case Failed", ExtentColor.RED));
				getTestLogger().log(Status.FAIL,
						MarkupHelper.createLabel(result.getThrowable() + " - Test Case Failed", ExtentColor.RED));
				GlobalVariables.TEST_RESULT_COUNT.add("fail");
			}

			else if (result.getStatus() == ITestResult.SKIP) {
				getTestLogger().log(Status.SKIP,
						MarkupHelper.createLabel(result.getName() + " - Test Case Skipped", ExtentColor.ORANGE));
				GlobalVariables.TEST_RESULT_COUNT.add("skip");
			} else if (result.getStatus() == ITestResult.SUCCESS) {
				getTestLogger().log(Status.PASS,
						MarkupHelper.createLabel(result.getName() + " Test Case PASSED", ExtentColor.GREEN));
				GlobalVariables.TEST_RESULT_COUNT.add("pass");
			}
		} else {
			if (result.getStatus() == ITestResult.FAILURE) {
				getTestLogger().log(Status.FAIL,
						MarkupHelper.createLabel(result.getName() + " - Test Case Failed", ExtentColor.RED));
				getTestLogger().log(Status.FAIL,
						MarkupHelper.createLabel(result.getThrowable() + " - Test Case Failed", ExtentColor.RED));
				GlobalVariables.TEST_RESULT_COUNT.add("fail");
			}

			else if (result.getStatus() == ITestResult.SKIP) {
				getTestLogger().log(Status.SKIP,
						MarkupHelper.createLabel(result.getName() + " - Test Case Skipped", ExtentColor.ORANGE));
				GlobalVariables.TEST_RESULT_COUNT.add("skip");
			} else if (result.getStatus() == ITestResult.SUCCESS) {
				getTestLogger().log(Status.PASS,
						MarkupHelper.createLabel(result.getName() + " Test Case PASSED", ExtentColor.GREEN));
				GlobalVariables.TEST_RESULT_COUNT.add("pass");
			}

		}

		if (Objects.nonNull(getActiveDriver())) {
			try {
				getActiveDriver().quit();
				setActiveDriver(null);
			} catch (

			Exception e) {
				logger.info(e.getMessage());
			}
		}

		if (Objects.nonNull(getHealingDriver())) {
			try {
				getHealingDriver().quit();
				setHealingDriver(null);
			} catch (Exception e) {
				logger.info(e.getMessage());
			}
		}
		extent.flush();
		logger.info(">>>>>>>>>> Ends of " + method.getName() + " <<<<<<<<<<");

	}

	@AfterTest(groups = { "sanity", "regression" })
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void getResult(ITestContext testContext) {
		logger.info(">>>>>>>>>> Start of @AfterTest <<<<<<<<<<");
		extent.flush();
		logger.info(">>>>>>>>>> End of @AfterTest <<<<<<<<<<");
	}

	@AfterSuite(groups = { "sanity", "regression" })
	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public void afterSuite() throws IOException, FrameworkException, InterruptedException {
		logger.info(">>>>>>>>>> Start of @AfterSuite <<<<<<<<<<");
		ExtentManager.getReporter("", "", "").flush();
		try {
			if (isEmailSend.equalsIgnoreCase("Yes")) {
				EmailBySMTP.SendMailWithBrokenLinkBrokenImageLink();
			}
		} catch (Exception e) {
			logger.info("Error in afterSuite" + e);
		}
		logger.info(">>>>>>>>>> Start S3 <<<<<<<<<<");
		logger.info(">>>>>>>>>> " + DetailReport.getReportLocation() + " <<<<<<<<<<");

	}

	final public void processError(Throwable t) throws Throwable {
		logger.info("Error while running the test." + t);
		throw t;
	}

	/**
	 * Method Description: Describe the purpose of this method.
	 * 
	 * @param: List parameters and their purpose if applicable.
	 * @return: Describe return type if applicable.
	 */
	public synchronized static ExtentTest getTestLogger() {
		return getMethodLevelLogger().get();
	}

	public static DetailReport detailReport;
	protected SoftAssert softAssert;

}
