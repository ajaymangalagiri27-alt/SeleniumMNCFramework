package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPagePF;
import utilities.ConfigReader;

public class LoginPFTest extends BaseTest {

    @Test
    public void loginUsingPF() {

    	getDriver().get(
                ConfigReader.getProperty("url"));

        LoginPagePF login =
                new LoginPagePF(getDriver());

        login.login(
                "standard_user",
                "secret_sauce");

        Assert.assertTrue(
        		getDriver().getCurrentUrl()
                      .contains("inventory"));

        System.out.println(
                "PAGE FACTORY LOGIN SUCCESS");
    }
}