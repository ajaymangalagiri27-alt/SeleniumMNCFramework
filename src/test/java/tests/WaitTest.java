package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.ScreenshotUtility;

public class WaitTest extends BaseTest {

    @Test
    public void loginTest() throws Exception {

    	getDriver().get("https://www.saucedemo.com/");

        LoginPage login = new LoginPage(getDriver());

        login.enterUsername("standard_user");

        login.enterPassword("secret_sauce");

        login.clickLogin();

        ScreenshotUtility screenshot =
                new ScreenshotUtility(getDriver());

        screenshot.captureScreenshot("LoginSuccess");

        System.out.println(getDriver().getTitle());
    }
}