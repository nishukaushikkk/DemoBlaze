package PageClasses;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryPage {

    WebDriver driver;

    public CategoryPage(WebDriver driver){
        this.driver = driver;
    }

    // Locators

    By laptopsCategory = By.xpath("//a[text()='Laptops']");
    By productTitles = By.xpath("//div[@class='card-block']/h4/a");


    // Click Laptops Category

    public void clickLaptops() {

        driver.findElement(laptopsCategory).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitles));
    }


    // Get All Laptop Names

    public List<WebElement> getLaptopList() {

        return driver.findElements(productTitles);
    }

}