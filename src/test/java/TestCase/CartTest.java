package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageClasses.CartPage;
import PageClasses.LoginPage;
import TestBase.BaseTest;

public class CartTest extends BaseTest {

    @Test
    void testCartFunctionality() throws InterruptedException {

        logger.info("Starting Cart Test");

        // Login First
        LoginPage lp = new LoginPage(driver);

        logger.info("Click Login");
        lp.Login();

        logger.info("Enter Username");
        lp.setUserName(get_userName());

        logger.info("Enter Password");
        lp.setPassword(get_passWord());

        logger.info("Click Login");
        lp.clickLogin();

        lp.verifyLogin();

        logger.info("Login Successful");

        // Cart Functionality

        CartPage cp = new CartPage(driver);

        logger.info("Selecting Product");
        cp.selectProduct();

        logger.info("Adding Product to Cart");
        cp.clickAddToCart();

        logger.info("Opening Cart");
        cp.openCart();

        String product = cp.getCartProduct();

        logger.info("Verifying Product in Cart");

        Assert.assertTrue(product.length() > 0);

        logger.info("Product Added Successfully");

        // Optional Delete

        cp.deleteProduct();

        logger.info("Cart Test Passed");

    }

}