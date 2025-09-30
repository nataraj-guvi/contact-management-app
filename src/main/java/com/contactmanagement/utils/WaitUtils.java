package com.contactmanagement.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class WaitUtils {
	//private static final int DEFAULT_TIMEOUT = 10;
	protected WebDriver driver;
	protected WebDriverWait wait;

	public WaitUtils(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	 public boolean isElementVisible(WebElement element, int timeoutSeconds) {
	        try {
	            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	            customWait.until(ExpectedConditions.visibilityOf(element));
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    }
	 public WebElement waitForElementVisible(WebElement element) {
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }
	
	public WebElement waitForElementClickable(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void  waitForElementInvisible(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	public void waitForTextToBePresent(WebElement element, String text) {
		wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	}
	public void waitForUrlToContain(String text) {
		wait.until(ExpectedConditions.urlContains(text));
	}
	public void waitForTitleToContain(String text) {
		wait.until(ExpectedConditions.titleContains(text));
	}
	public void waitForAlertToBePresent() {
		wait.until(ExpectedConditions.alertIsPresent());
	}
	public void waitForFrameToBeAvailable(String frameId) {
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameId));
	}
	public void waitForAllElementsVisible(List<WebElement> elements) {
		wait.until(ExpectedConditions.visibilityOfAllElements(elements));
	}
	public void waitForAnyElementVisible(List<WebElement> elements) {
		wait.until(driver -> {
			for (WebElement element : elements) {
				if (element.isDisplayed()) {
					return true;
				}
			}
			return false;
		});
	}
	public void waitForElementVisible(WebElement element, String message) {
		WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(30));
		customWait.withMessage(message).until(ExpectedConditions.visibilityOf(element));
	}
	public FluentWait<WebDriver> getFluentWait(int timeoutSeconds, int pollingSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofSeconds(pollingSeconds)).ignoring(Exception.class);
	}
	public void waitForElementVisible(WebElement element, int timeoutSeconds) {
		WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
		customWait.until(ExpectedConditions.visibilityOf(element));
	}
	public void waitForJavascriptToLoad() {
		wait.until(driver -> {
			String script = "return document.readyState";
			Object result = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(script);
			return result.equals("complete");
		});
	}
	public void waitForJQueryToLoad() {
		wait.until(driver -> {
			String script = "return jQuery.active == 0";
			Object result = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(script);
			return Boolean.TRUE.equals(result);
		});
	}

}