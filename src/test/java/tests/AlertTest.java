package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.BaseTest;

public class AlertTest extends BaseTest {

    @Test
    public void handleAllAlerts() throws Exception {

    	getDriver().get("https://demoqa.com/alerts");

        // ==========================
        // 1. SIMPLE ALERT
        // ==========================

    	getDriver().findElement(
                By.id("alertButton"))
                .click();

        Alert alert =
        		getDriver().switchTo().alert();

        System.out.println(
                "Simple Alert Text = "
                + alert.getText());

        alert.accept();

        System.out.println(
                "Simple Alert Accepted");


        // ==========================
        // 2. TIMER ALERT
        // ==========================

        getDriver().findElement(
                By.id("timerAlertButton"))
                .click();

        WebDriverWait wait =
                new WebDriverWait(
                		getDriver(),
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.alertIsPresent());

        Alert timerAlert =
        		getDriver().switchTo().alert();

        System.out.println(
                "Timer Alert Text = "
                + timerAlert.getText());

        timerAlert.accept();

        System.out.println(
                "Timer Alert Accepted");


        // ==========================
        // 3. CONFIRM ALERT
        // ==========================

        getDriver().findElement(
                By.id("confirmButton"))
                .click();

        Alert confirmAlert =
        		getDriver().switchTo().alert();

        System.out.println(
                "Confirm Alert Text = "
                + confirmAlert.getText());

        confirmAlert.dismiss();

        System.out.println(
                "Confirm Alert Dismissed");


        // ==========================
        // 4. PROMPT ALERT
        // ==========================

        getDriver().findElement(
                By.id("promtButton"))
                .click();

        Alert promptAlert =
        		getDriver().switchTo().alert();

        System.out.println(
                "Prompt Alert Text = "
                + promptAlert.getText());

        promptAlert.sendKeys("Mahesh");

        promptAlert.accept();

        System.out.println(
                "Prompt Alert Accepted");
    }
}