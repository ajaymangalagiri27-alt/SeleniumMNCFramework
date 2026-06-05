package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.ElementUtility;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {

	    super(driver);

        this.driver = driver;

        elementUtil = new ElementUtility(driver);
    }

    By checkoutButton =
            By.id("checkout");

    public void clickCheckout() {

        elementUtil.clickElement(checkoutButton);
    }
}