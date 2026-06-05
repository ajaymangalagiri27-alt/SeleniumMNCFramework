package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import base.BaseTest;

public class GoogleTest extends BaseTest {

    @Test
    public void loginTest() {

    	getDriver().get("https://id.heroku.com/login");
        
    	getDriver().findElement(By.xpath("//span[text()='Sign Up']")).click();
    	getDriver().findElement(By.id("first_name")).sendKeys("Sharun");
    	getDriver().findElement(By.id("last_name")).sendKeys("Kundam");
    	getDriver().findElement(By.id("email")).sendKeys("Sharun@gmail.com");
    	getDriver().findElement(By.id("company")).sendKeys("Sweety Solutions");
     // Locate dropdown element
        WebElement countryDropdown =
        		getDriver().findElement(By.id("self_declared_country"));

        // Create Select object
        Select select = new Select(countryDropdown);

        // Select India by visible text
        select.selectByVisibleText("India");
        
        getDriver().findElement(By.id("signup-button")).click();
        
        

    }
}