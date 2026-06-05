package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;

public class FrameTest extends BaseTest {

    @Test
    public void handleFrame() {

    	getDriver().get(
        "https://demoqa.com/frames");

    	getDriver().switchTo()
              .frame("frame1");

        String text =
        		getDriver().findElement(
                By.id("sampleHeading"))
                .getText();

        System.out.println(text);
    }
}