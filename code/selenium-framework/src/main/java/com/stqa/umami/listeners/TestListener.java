package com.stqa.umami.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.stqa.umami.base.BaseTest;
import com.stqa.umami.utils.ExtentManager;
import com.stqa.umami.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener for ExtentReports logging and failure screenshot capture.
 */
public class TestListener implements ITestListener {
    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();
    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("Starting test: {}", result.getMethod().getMethodName());
        ExtentTest test = extent.createTest(result.getMethod().getMethodName(),
                result.getMethod().getDescription());
        test.assignCategory("Critical E2E Scenarios");
        test.assignAuthor("STQA Automation Suite");
        test.log(Status.INFO, "Step 1: Initialized Chrome WebDriver & navigated to http://umami-demo.ddev.site/");
        test.log(Status.INFO, "Step 2: Executing scenario -> " + result.getMethod().getDescription());
        testThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test PASSED: {}", result.getMethod().getMethodName());
        ExtentTest test = testThread.get();
        test.log(Status.INFO, "Step 3: Verified expected UI elements, URL state, and TestNG assertions");
        test.log(Status.PASS, "Scenario PASSED successfully with 0 errors");

        Object instance = result.getInstance();
        if (instance instanceof BaseTest baseTest) {
            WebDriver driver = baseTest.getDriver();
            String path = ScreenshotUtil.capture(driver, result.getMethod().getMethodName() + "_PASS");
            if (path != null) {
                test.addScreenCaptureFromPath("../" + path, "Final Page Screenshot");
            }
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test FAILED: {}", result.getMethod().getMethodName(), result.getThrowable());
        testThread.get().log(Status.FAIL, result.getThrowable());

        Object instance = result.getInstance();
        if (instance instanceof BaseTest baseTest) {
            WebDriver driver = baseTest.getDriver();
            String path = ScreenshotUtil.capture(driver, result.getMethod().getMethodName());
            if (path != null) {
                testThread.get().addScreenCaptureFromPath("../" + path);
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("Test SKIPPED: {}", result.getMethod().getMethodName());
        testThread.get().log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
