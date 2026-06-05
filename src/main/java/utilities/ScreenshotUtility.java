package utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

    WebDriver driver;

    public ScreenshotUtility(WebDriver driver) {

        this.driver = driver;
    }

    public void captureScreenshot(String fileName)
            throws IOException {

        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File destination = new File(
                "./screenshots/" + fileName + ".png");

        //Files.copy(source.toPath(), destination.toPath());
        Files.copy(
        	    source.toPath(),
        	    destination.toPath(),
        	    java.nio.file.StandardCopyOption.REPLACE_EXISTING
        	);

        System.out.println("Screenshot captured");
    }
}