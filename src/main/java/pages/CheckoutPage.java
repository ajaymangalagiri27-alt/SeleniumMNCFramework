package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.ElementUtility;

public class CheckoutPage extends BasePage {

	public CheckoutPage(WebDriver driver) {

	    super(driver);

        this.driver = driver;

        elementUtil = new ElementUtility(driver);
    }

    By firstName = By.id("first-name");

    By lastName = By.id("last-name");

    By postalCode = By.id("postal-code");

    By continueBtn = By.id("continue");

    By finishBtn = By.id("finish");

    By completeHeader = By.className("complete-header");

    public void enterFirstName(String name) {

        elementUtil.enterText(firstName, name);
    }

    public void enterLastName(String name) {

        elementUtil.enterText(lastName, name);
    }

    public void enterPostalCode(String code) {

        elementUtil.enterText(postalCode, code);
    }

    public void clickContinue() {

        elementUtil.clickElement(continueBtn);
    }

    public void clickFinish() {

        elementUtil.clickElement(finishBtn);
    }

    public String getSuccessMessage() {

        return driver.findElement(completeHeader)
                     .getText();
    }
}