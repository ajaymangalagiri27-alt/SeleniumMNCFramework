package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementUtility {

    WebDriver driver;

    public ElementUtility(WebDriver driver) {

        this.driver = driver;
    }

    public void clickElement(By locator) {

        driver.findElement(locator).click();
    }

    public void enterText(By locator, String text) {

        driver.findElement(locator).sendKeys(text);
    }
}