//package tests;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import base.BaseTest;
//import pages.CartPage;
//import pages.CheckoutPage;
//import pages.InventoryPage;
//import pages.LoginPage;
//import utilities.ConfigReader;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//
//public class OrderFlowTest extends BaseTest {
//
//    @Test
//    public void completeOrder() throws Exception {
//
//    	getDriver().get(
//                ConfigReader.getProperty("url"));
//
//        LoginPage login =
//                new LoginPage(getDriver());
//
//        login.enterUsername("standard_user");
//
//        login.enterPassword("secret_sauce");
//
//        login.clickLogin();
//
//        InventoryPage inventory =
//                new InventoryPage(getDriver());
//
//        inventory.addBackpackToCart();
//
//        inventory.openCart();
//
//        CartPage cart =
//                new CartPage(getDriver());
//
//        cart.clickCheckout();
//
//        CheckoutPage checkout =
//                new CheckoutPage(getDriver());
//
//        checkout.enterFirstName("Mahesh");
//
//        checkout.enterLastName("Kumar");
//
//        checkout.enterPostalCode("500001");
//
//        checkout.clickContinue();
//
//        checkout.clickFinish();
//
//        // TEMPORARY DEBUG
//        Thread.sleep(2000);
//
//        logger.info(
//                "CURRENT URL = "
//                + getDriver().getCurrentUrl());
//
//        String actualMessage =
//                checkout.getSuccessMessage();
//
//       logger.info(
//                "SUCCESS MESSAGE = "
//                + actualMessage);
//
//        Assert.assertEquals(
//                actualMessage,
//                "Thank you for your order!");
//
//        logger.info(
//                "ORDER SUCCESSFUL");
//    }
//    private static final Logger logger =
//            LogManager.getLogger(
//            OrderFlowTest.class);
//}
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class OrderFlowTest extends BaseTest {

    @Test
    public void completeOrder()
            throws Exception {

        System.out.println(
                "OrderFlow START = "
                + Thread.currentThread().getId());

        Thread.sleep(15000);

        getDriver().get(
                ConfigReader.getProperty("url"));

        LoginPage login =
                new LoginPage(getDriver());

        login.enterUsername("standard_user");

        login.enterPassword("secret_sauce");

        login.clickLogin();

        InventoryPage inventory =
                new InventoryPage(getDriver());

        inventory.addBackpackToCart();

        inventory.openCart();

        CartPage cart =
                new CartPage(getDriver());

        cart.clickCheckout();

        CheckoutPage checkout =
                new CheckoutPage(getDriver());

        checkout.enterFirstName("Mahesh");

        checkout.enterLastName("Kumar");

        checkout.enterPostalCode("500001");

        checkout.clickContinue();

        checkout.clickFinish();

        String actualMessage =
                checkout.getSuccessMessage();

        Assert.assertEquals(
                actualMessage,
                "Thank you for your order!");

        System.out.println(
                "ORDER SUCCESSFUL");
    }
}