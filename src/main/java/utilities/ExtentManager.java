package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extent;   // Shared ExtentReports instance

    public static ExtentReports getInstance() {

        if (extent == null) {     // Create ExtentReports object only if it does not already exist

        	// Create Spark Reporter and specify report location
            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                            "./reports/ExtentReport.html");

            reporter.config().setReportName("Automation Test Report");   // Set report name displayed in the report

            reporter.config().setDocumentTitle("Selenium Framework");    // Set browser tab title for the report

            extent = new ExtentReports();      // Create ExtentReports object

            extent.attachReporter(reporter);   // Attach Spark Reporter to ExtentReports
        }

        return extent;      // Return ExtentReports instance
    }
}