package com.contactmanagement.base;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.contactmanagement.pages.LoginPage;
import com.contactmanagement.utils.ConfigReader;
import java.time.Duration;
import java.util.UUID;

public abstract class TestBase {
	protected static final Logger logger = LogManager.getLogger(TestBase.class);
    protected WebDriver driver;
    protected ConfigReader config;
    
    protected WebDriverWait wait;
    

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        config = new ConfigReader();
    
        String actualBrowser = browser != null ? browser : config.getProperty("browser", "chrome");
        ThreadContext.put("browser", actualBrowser.toUpperCase());
        ThreadContext.put("thread", Thread.currentThread().getName());
        
        logger.info("========== Test Setup Started ==========");
        logger.info("Initializing browser: {}", actualBrowser);
        logger.info("Thread: {}", Thread.currentThread().getName());
        initializeDriver(actualBrowser);
        logger.info("Browser initialized successfully");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        logger.debug("Browser window maximized");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        logger.debug("Implicit wait set to 10 seconds");
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
       
        String baseUrl = (config.getProperty("base.url"));
        
        logger.info("Navigating to URL: {}", baseUrl);
        driver.get(baseUrl);
        logger.info("========== Test Setup Completed ==========");
       /// storeTestData("browser", actualBrowser);
    }

    protected void navigateToSignUpPage() {
        try {
          
            driver.get(config.getProperty("base.url"));
            LoginPage loginPage = new LoginPage(driver);
            if (loginPage.isSignUpLinkDisplayed()) {
                loginPage.navigateToSignUp();
            } else {
               
                driver.get(config.getProperty("base.url") + "/signup");
            }
        } catch (Exception e) {
           
            driver.get(config.getProperty("base.url") + "/signup");
        }
    }
    
    public void completeUserRegistrationAndAddContact(String firstName, String lastName, 
            String email, String password,
            String phone, String birthdate,
            String street1, String street2,
            String city, String state, 
            String postalCode, String country) {
driver.get(config.getProperty("base.url") + "/signup");
driver.findElement(By.id("firstName")).sendKeys(firstName);
driver.findElement(By.id("lastName")).sendKeys(lastName);
driver.findElement(By.id("email")).sendKeys(email);
driver.findElement(By.id("password")).sendKeys(password);
driver.findElement(By.id("submit")).click();
if (driver.getCurrentUrl().contains("addContact")) {
    driver.findElement(By.id("firstName")).sendKeys(firstName);
    driver.findElement(By.id("lastName")).sendKeys(lastName);
    driver.findElement(By.id("email")).sendKeys(email);
    driver.findElement(By.id("phone")).sendKeys(phone);
    driver.findElement(By.id("submit")).click();
}

driver.findElement(By.id("add-contact")).click();
driver.findElement(By.id("firstName")).sendKeys(firstName);
driver.findElement(By.id("lastName")).sendKeys(lastName);
driver.findElement(By.id("birthdate")).sendKeys(birthdate);
driver.findElement(By.id("email")).sendKeys(email);
driver.findElement(By.id("phone")).sendKeys(phone);
driver.findElement(By.id("street1")).sendKeys(street1);
if (street2 != null && !street2.isEmpty()) {
    driver.findElement(By.id("street2")).sendKeys(street2);
}

driver.findElement(By.id("city")).sendKeys(city);
driver.findElement(By.id("stateProvince")).sendKeys(state);
driver.findElement(By.id("postalCode")).sendKeys(postalCode);
driver.findElement(By.id("country")).sendKeys(country);
driver.findElement(By.id("submit")).click();
}

//
//public String generateUniqueEmail() {
//return "user_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
//}
//
//public String generateUniquePhone() {
//return "555-" + (100 + (int)(Math.random() * 900)) + "-" + (1000 + (int)(Math.random() * 9000));
//}
    private void initializeDriver(String browser) {

         
        switch (browser.toLowerCase()) {
            case "chrome":
            	 logger.debug("Setting up ChromeDriver");
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--disable-infobars");               
                driver = new ChromeDriver(chromeOptions);
                logger.info("ChromeDriver initialized successfully");
                break;
          
            case "firefox":
            	 logger.debug("Setting up FirefoxDriver");
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
              firefoxOptions.addArguments("--disable-notifications");
                driver = new FirefoxDriver(firefoxOptions);
                logger.info("FirefoxDriver initialized successfully");
                break;
            case "edge":
            	  logger.debug("Setting up EdgeDriver");
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--disable-notifications");
                driver = new EdgeDriver(edgeOptions);
                logger.info("EdgeDriver initialized successfully");
                break;
            case "safari":
            	logger.debug("Setting up SafariDriver");
                SafariOptions safariOptions = new SafariOptions();
                driver = new SafariDriver(safariOptions);
                logger.info("SafariDriver initialized successfully");
                break;
            default:
            	logger.error("Unsupported browser: {}", browser);
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

public WebDriver getDriver() {
    return driver;
}

@AfterMethod
public void tearDown() {
    if (driver != null) {
        driver.quit();
        System.out.println("Browser closed successfully");
    }
}
	
}
