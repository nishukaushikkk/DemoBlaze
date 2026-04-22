package PageClasses;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver){
        this.driver = driver;
    }

    // Locators

    By firstProduct = By.xpath("(//div[@class='card h-100']//a)[1]");
    By addToCartBtn = By.xpath("//a[text()='Add to cart']");
    By cartMenu = By.xpath("//a[@id='cartur']");
    By cartProduct = By.xpath("//tbody/tr/td[2]");
    By deleteBtn = By.xpath("//a[text()='Delete']");


    // Select Product
    public void selectProduct() {
        driver.findElement(firstProduct).click();
    }

    // Add to Cart
    public void clickAddToCart() {

        driver.findElement(addToCartBtn).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.alertIsPresent());

        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    // Go to Cart Page
    public void openCart() {

        driver.findElement(cartMenu).click();
    }

    // Verify Product in Cart
    public String getCartProduct() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(cartProduct));

        return driver.findElement(cartProduct).getText();
    }

    // Delete Product
    public void deleteProduct() {

        driver.findElement(deleteBtn).click();
    }

}