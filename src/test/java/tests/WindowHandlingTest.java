package tests;

import java.util.Set;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;

public class WindowHandlingTest extends BaseTest {

    @Test
    public void handleWindows() {

    	getDriver().get(
            "https://the-internet.herokuapp.com/windows");

        String parentWindow =
        		getDriver().getWindowHandle();

        System.out.println(
                "Parent Window = "
                + parentWindow);

        getDriver().findElement(
                By.linkText("Click Here"))
                .click();

        Set<String> allWindows =
        		getDriver().getWindowHandles();

        for(String window : allWindows) {

            if(!window.equals(parentWindow)) {

            	getDriver().switchTo().window(window);

                System.out.println(
                        "Child Title = "
                        + getDriver().getTitle());

                getDriver().close();

                System.out.println(
                        "Child Window Closed");
            }
        }

        getDriver().switchTo()
              .window(parentWindow);

        System.out.println(
                "Back To Parent Window");
    }
}