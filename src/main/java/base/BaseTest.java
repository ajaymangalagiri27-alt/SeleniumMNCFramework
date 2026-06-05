//package base;
//
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Optional;
//import org.testng.annotations.Parameters;
//
//import utilities.DriverFactory;
//
//public class BaseTest {
//
//    private static ThreadLocal<WebDriver> driver =
//            new ThreadLocal<>();
//
//    public static WebDriver getDriver() {
//
//        return driver.get();
//    }
//
//    @Parameters("browser")
//    @BeforeMethod
//    public void setup(
//            @Optional("chrome")
//            String browser) {
//
//        WebDriver localDriver =
//                DriverFactory.getDriver(browser);
//
//        driver.set(localDriver);
//
//        getDriver().manage().window().maximize();
//
//        getDriver().manage().timeouts()
//                .implicitlyWait(Duration.ofSeconds(10));
//    }
//
//    @AfterMethod
//    public void teardown() {
//
//        if(getDriver() != null) {
//
//            getDriver().quit();
//
//            driver.remove();
//        }
//    }
//}
package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import utilities.DriverFactory;

public class BaseTest {

    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static WebDriver getDriver() {

        return driver.get();
    }

    @Parameters("browser")
    @BeforeMethod
    public void setup(
            @Optional("chrome")
            String browser) {

        System.out.println(
                "Launching Browser = "
                + browser);

        WebDriver localDriver =
                DriverFactory.getDriver(browser);

        driver.set(localDriver);

        getDriver().manage().window().maximize();

        getDriver().manage().timeouts()
                .implicitlyWait(
                Duration.ofSeconds(10));
    }

    @AfterMethod
    public void teardown() {

        if(getDriver() != null) {

            getDriver().quit();

            driver.remove();
        }
    }
}