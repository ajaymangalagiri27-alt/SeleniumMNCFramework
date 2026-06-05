package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseTest;

public class WebTableTest extends BaseTest {

    @Test
    public void getRowCount() {

    	getDriver().get(
        "https://the-internet.herokuapp.com/tables");

        List<WebElement> rows =
        		getDriver().findElements(
                By.xpath("//table[@id='table1']/tbody/tr"));

        System.out.println(
                "Row Count = " + rows.size());
        
        List<WebElement> cols =
        		getDriver().findElements(
                By.xpath("//table[@id='table1']/thead/tr/th"));

        System.out.println(
                "Column Count = " + cols.size());
        
        // Print Entire Table
        for(WebElement row : rows) {

            System.out.println(row.getText());
        }
        
        // Verify User Exists
        boolean found = false;

        for(WebElement row : rows) {

            if(row.getText().contains("Jason")) {

                found = true;

                break;
            }
        }

        System.out.println(found);
        getDriver().findElement(
        		By.xpath(
        		"//td[text()='Jason']/following-sibling::td/a[text()='edit']"))
        		.click();
    }
}