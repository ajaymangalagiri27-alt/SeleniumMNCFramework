package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HeaderComponent {

    WebDriver driver;

    public HeaderComponent(WebDriver driver) {

        this.driver = driver;
    }

    By cartIcon =
            By.className("shopping_cart_link");

    public void openCart() {

        driver.findElement(cartIcon)
              .click();
    }
}