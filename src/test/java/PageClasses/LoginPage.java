package PageClasses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    By login = By.xpath("//a[@id='login2']");
    By txt_username_loc = By.xpath("//input[@id='loginusername']");
    By txt_password_loc = By.xpath("//input[@id='loginpassword']");
    By btn_login_loc = By.xpath("//button[text()='Log in']");
    By userProfile = By.xpath("//a[@id='nameofuser']");


    public void Login() {
        driver.findElement(login).click();
    }

    public void setUserName(String user) {
        driver.findElement(txt_username_loc).clear();
        driver.findElement(txt_username_loc).sendKeys(user);
    }

    public void setPassword(String pwd) {
        driver.findElement(txt_password_loc).clear();
        driver.findElement(txt_password_loc).sendKeys(pwd);
    }

    public void clickLogin() {
        driver.findElement(btn_login_loc).click();
    }

    public String verifyLogin(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(userProfile));

        return driver.findElement(userProfile).getText();
    }

}