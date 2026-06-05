package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.ElementUtility;

public class InventoryPage extends BasePage {

	public InventoryPage(WebDriver driver) {

	    super(driver);

        this.driver = driver;

        elementUtil = new ElementUtility(driver);
    }

    By backpack =
            By.id("add-to-cart-sauce-labs-backpack");

    By cart =
            By.className("shopping_cart_link");

    public void addBackpackToCart() {

        elementUtil.clickElement(backpack);
    }

    public void openCart() {

        elementUtil.clickElement(cart);
    }
}