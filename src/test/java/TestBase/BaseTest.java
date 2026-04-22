package TestBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;

public class BaseTest {

    public WebDriver driver;
    public Logger logger;
    public static Properties p;

    @BeforeClass
    @Parameters({"os","browser"})
    public void setup(
            @Optional("windows") String os,
            @Optional("chrome") String br) throws IOException {

        // Load Config File
        FileInputStream file = new FileInputStream(
        System.getProperty("user.dir") + "/src/test/resources/config.properties");

        p = new Properties();
        p.load(file);

        // Logger
        logger = LogManager.getLogger(this.getClass());

        // Launch Browser
        switch(br.toLowerCase()) {

        case "chrome":
            ChromeOptions Coptions = new ChromeOptions();
            Coptions.addArguments("--headless=new");
            Coptions.addArguments("--window-size=1920,1080");
            driver = new ChromeDriver(Coptions);
            break;

        case "edge":
            EdgeOptions Eoptions = new EdgeOptions();
            Eoptions.addArguments("--headless=new");
            driver = new EdgeDriver(Eoptions);
            break;

        default:
            System.out.println("No matching browser..");
            return;
        }

        driver.manage().deleteAllCookies();

        driver.manage().timeouts().implicitlyWait(
        Duration.ofSeconds(Integer.parseInt(p.getProperty("implicitWait","10"))));

        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }


    // Get Username
    public String get_userName() {
        return p.getProperty("username");
    }


    // Get Password
    public String get_passWord() {
        return p.getProperty("password");
    }


    // Screenshot Method
    public String captureScreen(WebDriver driver,String tname) throws IOException {

        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

        File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String targetDir = System.getProperty("user.dir") + "/screenshots/";

        File dir = new File(targetDir);

        if(!dir.exists()) {
            dir.mkdirs();
        }

        String targetFilePath = targetDir + tname + "_" + timeStamp + ".png";

        File targetFile = new File(targetFilePath);

        FileUtils.copyFile(sourceFile, targetFile);

        return targetFilePath;
    }


    // Random String
    public String randomeString() {

        String generatedString = RandomStringUtils.randomAlphabetic(5);

        return generatedString;
    }


    @AfterClass
    public void tearDown() {

        driver.quit();
    }

}