package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    int count = 0;   // Tracks the number of retry attempts

    int maxTry = 2;   // Maximum number of retry attempts allowed

    @Override
    public boolean retry(ITestResult result) {

        if (count < maxTry) {      // Check if retry count is less than maximum retries

            count++;  // Increment retry counter

         // Print retry information in console
            System.out.println(
                    "RETRYING TEST: "
                    + result.getName());

            return true;     // Return false when retry limit is reached
        }

        return false;     // Return false when retry limit is reached
    }
}