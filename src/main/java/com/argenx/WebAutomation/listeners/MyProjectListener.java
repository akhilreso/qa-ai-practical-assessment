package com.argenx.WebAutomation.listeners;

import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.seleniumUtils.DetailReport;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.logging.Logger;

public class MyProjectListener extends BaseLib implements ITestListener  {

    private static int iPassCount, iFailCount, iSkippedCount = 0;
    private long startTime;
    private Logger logger = Logger.getLogger(MyProjectListener.class.getName());

    /**
     * Captures a screenshot and attaches it to the Extent Report.
     *
     * @param result The test result to associate with the screenshot.
     * @param status The status to log in the report.
     */
    private synchronized void captureScreenshot(ITestResult result, Status status) {
        WebDriver driver = BaseLib.getActiveDriver();
        if (driver == null) {
            logger.warning("WebDriver is null. Cannot capture screenshot.");
            return;
        }

        String screenshotPath = DetailReport.getReportLocation() + "/" + result.getName() + ".png";
        try {
            // Ensure the directory exists
            File screenshotDir = new File(DetailReport.getReportLocation());
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Capture screenshot
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshot, new File(screenshotPath));

            // Attach screenshot to Extent Report
            if (getTestLogger() != null) {
                getTestLogger().log(status, "Screenshot captured.",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } else {
                logger.warning("Test logger is null. Cannot attach screenshot.");
            }
        } catch (IOException e) {
            logger.warning("Failed to capture screenshot: " + e.getMessage());
        }
    }

    

    @Override
    public synchronized void onStart(ITestContext context) {
        startTime = System.currentTimeMillis();
        logger.info("Starting test suite: " + context.getName());
    }

    @Override
    public synchronized void onTestStart(ITestResult result) {
        logger.info("Starting test: " + result.getName());
        ExtentTest child = getClassLevelLogger().get().createNode(result.getName());
        BaseLib.getMethodLevelLogger().set(child);
        captureScreenshot(result, Status.INFO); // Capture initial step screenshot
    }

    @Override
    public synchronized void onTestSuccess(ITestResult result) {
        iPassCount++;
        if (getTestLogger() != null) {
            getTestLogger().log(Status.PASS,
                    MarkupHelper.createLabel(result.getName() + " PASSED ", ExtentColor.GREEN));
        }
        captureScreenshot(result, Status.PASS); // Capture screenshot for successful test
        logger.info("Test passed: " + result.getName());
    }

    @Override
    public synchronized void onTestFailure(ITestResult result) {
        iFailCount++;
        if (getTestLogger() != null) {
            String exceptionMessage = Arrays.toString(result.getThrowable().getStackTrace());
            getTestLogger()
                    .fail("<details><summary><b><font color=red>Exception Occurred: Click to see</font></b></summary>"
                            + exceptionMessage.replaceAll(",", "<br>") + "</details>");
            getTestLogger().log(Status.FAIL, MarkupHelper.createLabel(result.getName() + " FAILED ", ExtentColor.RED));
        }
        captureScreenshot(result, Status.FAIL); // Capture screenshot for failed test
        logger.info("Test failed: " + result.getName());
    }

    @Override
    public synchronized void onTestSkipped(ITestResult result) {
        iSkippedCount++;
        if (getTestLogger() != null) {
            getTestLogger().log(Status.SKIP,
                    MarkupHelper.createLabel(result.getName() + " SKIPPED ", ExtentColor.ORANGE));
        }
        captureScreenshot(result, Status.SKIP); // Capture screenshot for skipped test
        logger.info("Test skipped: " + result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // No implementation needed
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Test suite finished: " + context.getName());
    }
}
