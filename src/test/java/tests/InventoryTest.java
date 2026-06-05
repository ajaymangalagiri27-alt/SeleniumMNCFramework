//package tests;
//
//import org.testng.annotations.Test;
//
//import base.BaseTest;
//import pages.InventoryPage;
//import pages.LoginPage;
//import utilities.ConfigReader;
//
//public class InventoryTest extends BaseTest {
//
//    @Test
//    public void addItemToCart() {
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
//        System.out.println(
//                "ITEM ADDED TO CART");
//    }
//}
package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class InventoryTest extends BaseTest {

    @Test
    public void addItemToCart()
            throws Exception {

        System.out.println(
                "Inventory START = "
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

        System.out.println(
                "ITEM ADDED TO CART");
    }
}