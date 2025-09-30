package com.contactmanagement.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.contactmanagement.utils.WaitUtils;
import java.time.Duration;


public abstract class BasePage {
	protected WebDriver driver;
	protected WaitUtils waitUtils;
	protected WebDriverWait wait;
	protected static final Logger logger = LogManager.getLogger(BasePage.class);

	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtils(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
		waitForPageToLoad();
	}

	protected void waitForPageToLoad() {
		try {

			wait.until(driver -> {
				String readyState = ((org.openqa.selenium.JavascriptExecutor) driver)
						.executeScript("return document.readyState").toString();
				return readyState.equals("complete");
			});
		} catch (Exception e) {
			System.out.println("Page load wait interrupted: " + e.getMessage());
		}
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	public void refreshPage() {
		driver.navigate().refresh();
		waitForPageToLoad();
	}

	public void navigateBack() {
		driver.navigate().back();
		waitForPageToLoad();
	}

	public void navigateForward() {
		driver.navigate().forward();
		waitForPageToLoad();
	}

	public boolean isPageLoaded() {
		try {
			return driver.getCurrentUrl() != null && driver.getTitle() != null && !driver.getTitle().isEmpty();
		} catch (Exception e) {
			return false;
		}
	}

	protected WebDriver getDriver() {
		return driver;
	}

	protected WaitUtils getWaitUtils() {
		return waitUtils;
	}
	
	 protected WebElement waitForElement(WebElement element) {
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    protected WebElement waitForElementToBeClickable(WebElement editButtons) {
	        return wait.until(ExpectedConditions.elementToBeClickable(editButtons));
	    }
}