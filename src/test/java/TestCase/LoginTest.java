package TestCase;
import org.testng.Assert;
import org.testng.annotations.Test;
import PageClasses.LoginPage;
import TestBase.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    void testLogin() {

        logger.info("Starting Login Test");

        LoginPage lp = new LoginPage(driver);

        logger.info("Clicking Login Button");
        lp.Login();

        logger.info("Entering Username");
        lp.setUserName(get_userName());

        logger.info("Entering Password");
        lp.setPassword(get_passWord());

        logger.info("Clicking Login");
        lp.clickLogin();

        //Assert.assertTrue(false);

        String text = lp.verifyLogin();

        logger.info("Verifying Login");

        Assert.assertTrue(text.contains("Welcome"));

        logger.info("Login Test Passed");
    }
}

