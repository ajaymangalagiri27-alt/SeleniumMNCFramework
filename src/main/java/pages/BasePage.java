package pages;

import org.openqa.selenium.WebDriver;

import utilities.ElementUtility;

public class BasePage {

    protected WebDriver driver;

    protected ElementUtility elementUtil;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        this.elementUtil =
                new ElementUtility(driver);
    }
}