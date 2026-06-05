package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.ScreenshotUtility;

@Listeners(listeners.TestListener.class)
public class ReportTest extends BaseTest {

    @Test(
        //retryAnalyzer = listeners.RetryAnalyzer.class,
        dataProvider = "loginData",
        dataProviderClass = utilities.DataProviderUtility.class
    )
    public void loginTest(String username,String password,String expectedResult) throws Exception {

    	getDriver().get("https://www.saucedemo.com/");

        LoginPage login = new LoginPage(getDriver());

        login.enterUsername(username);

        login.enterPassword(password);

        login.clickLogin();

        ScreenshotUtility screenshot =
                new ScreenshotUtility(getDriver());

        // SUCCESS LOGIN
        if(expectedResult.equals("SUCCESS")) {

            Assert.assertTrue(
            		getDriver().getCurrentUrl()
                          .contains("inventory"));

            System.out.println(
                    "SUCCESS LOGIN VERIFIED");
        }

        // FAILED LOGIN
        else if(expectedResult.equals("INVALID_LOGIN")) {

            String actualError =
            		getDriver().findElement(
                    By.cssSelector("h3"))
                    .getText();

            Assert.assertTrue(
                    actualError.contains(
                    "Username and password"));

            System.out.println(
                    "INVALID LOGIN VERIFIED");
        }
        else if(expectedResult.equals("LOCKED")) {

            String actualError =
            		getDriver().findElement(
                    By.cssSelector("h3"))
                    .getText();

            Assert.assertTrue(
                    actualError.contains(
                    "locked out"));

            System.out.println(
                    "LOCKED USER VERIFIED");
        }
    }
}