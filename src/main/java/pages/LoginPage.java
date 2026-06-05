package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.ElementUtility;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {

	    super(driver);

        this.driver = driver;

        elementUtil = new ElementUtility(driver);
    }

    By username = By.id("user-name");

    By password = By.id("password");

    By loginButton = By.id("login-button");

    public void enterUsername(String user) {

        elementUtil.enterText(username, user);
    }

    public void enterPassword(String pass) {

        elementUtil.enterText(password, pass);
    }

    public void clickLogin() {

        elementUtil.clickElement(loginButton);
    }
}