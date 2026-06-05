package listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utilities.ExtentManager;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getInstance();  // Get singleton instance of ExtentReports

    ExtentTest test;    // Represents individual test entry in Extent Report

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());  // Create a new test entry in Extent Report

        System.out.println("TEST STARTED: "+ result.getMethod().getMethodName());   // Print test start message in console
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("TEST PASSED");   // Mark test as passed in report

        System.out.println("TEST PASSED");     // Print success message in console
    }

    @Override
    public void onTestFailure(ITestResult result) {
    	try {
    		test.info("Test Failed and Retrying...");    // Add failure information in report

    		 // Create ScreenshotUtility object
    	    utilities.ScreenshotUtility screenshot = new utilities.ScreenshotUtility(base.BaseTest.getDriver());   

    	    screenshot.captureScreenshot(
    	            result.getMethod().getMethodName());

    	} catch (IOException e) {

    	    e.printStackTrace();   // Print exception details
    	}

        test.fail("TEST FAILED");      // Mark test as failed in report

        test.fail(result.getThrowable());     // Log actual exception/error in report

        System.out.println("TEST FAILED");     // Print failure message in console
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();    // Write all report data into HTML report file

        System.out.println("REPORT GENERATED");    // Print report generation message
    }
}