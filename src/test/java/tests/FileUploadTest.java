package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class FileUploadTest extends BaseTest {

    @Test
    public void uploadFile() {

    	getDriver().get(
        "https://the-internet.herokuapp.com/upload");

    	getDriver().findElement(
                By.id("file-upload"))
                .sendKeys(
                "C:\\Users\\ADMIN\\Downloads\\LoginData.xlsx");

    	getDriver().findElement(
                By.id("file-submit"))
                .click();

        String successText =
        		getDriver().findElement(
                By.tagName("h3"))
                .getText();

        System.out.println(successText);

        Assert.assertEquals(
                successText,
                "File Uploaded!");
    }
}