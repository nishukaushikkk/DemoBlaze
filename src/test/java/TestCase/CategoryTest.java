package TestCase;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageClasses.CategoryPage;
import TestBase.BaseTest;

public class CategoryTest extends BaseTest {

    @Test
    void verifyLaptopCategory() {

        logger.info("Starting Category Test");

        CategoryPage cp = new CategoryPage(driver);

        logger.info("Clicking Laptop Category");

        cp.clickLaptops();

        List<WebElement> laptops = cp.getLaptopList();

        logger.info("Checking Laptop Count");

        System.out.println("Total Laptops: " + laptops.size());

        Assert.assertTrue(laptops.size() > 0);

        logger.info("Laptop Category Displayed Successfully");

        // Print Laptop Names

        for(WebElement laptop : laptops) {

            System.out.println(laptop.getText());
        }

    }

}