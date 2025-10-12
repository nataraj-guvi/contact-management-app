package com.contactmanagement.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.contactmanagement.base.TestBase;

import com.contactmanagement.utils.WaitUtils;

public class LoginPage extends TestBase{
	protected WebDriver driver;
	protected WaitUtils waitUtils;

	@FindBy(id = "email")
	WebElement emailField;

	@FindBy(id = "password")
	WebElement passwordField;

	@FindBy(id = "submit")
	WebElement loginButton;

	@FindBy(css = "[data-testid='email-validation']")
	WebElement emailValidationMessage;

	@FindBy(css = "[data-testid='password-validation']")
	WebElement passwordValidationMessage;

	@FindBy(css = "[data-testid='error']")
	WebElement generalErrorMessage;

	@FindBy(css = "input[type='password']")
	WebElement passwordInput;

	@FindBy(id = "signup")
	WebElement signUpLink;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.waitUtils = new WaitUtils(driver);
		PageFactory.initElements(driver, this);
	}

	public void enterEmail(String email) {

		waitUtils.waitForElementVisible(emailField);
		emailField.clear();
		emailField.sendKeys(email);
	}

	public void enterPassword(String password) {
		waitUtils.waitForElementVisible(passwordField);
		passwordField.clear();
		passwordField.sendKeys(password);
	}

	public void clickLogin() {
		waitUtils.waitForElementClickable(loginButton);
		loginButton.click();
		waitUtils.waitForUrlToContain("contact-list");

	}

	public boolean waitForValidationMessages(int timeoutSeconds) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
			return wait.until(driver -> {
				String emailMsg = getEmailValidationMessage();
				String passwordMsg = getPasswordValidationMessage();
				return !emailMsg.toLowerCase().contains("no validation")
						|| !passwordMsg.toLowerCase().contains("no validation");
			});
		} catch (TimeoutException e) {
			return false;
		}
	}
	public String getEmailValidationMessage() {
		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
			wait.until(ExpectedConditions.visibilityOf(emailValidationMessage));
			return emailValidationMessage.getText();
		} catch (TimeoutException e) {
			return checkForHtml5Validation();
		} catch (Exception e) {
			return "No validation message found";
		}
	}

	public String getPasswordValidationMessage() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
			wait.until(ExpectedConditions.visibilityOf(passwordValidationMessage));
			return passwordValidationMessage.getText();
		} catch (TimeoutException e) {
			return checkForHtml5Validation();
		} catch (Exception e) {
			return "No validation message found";
		}
	}

	private String checkForHtml5Validation() {
		try {

			JavascriptExecutor js = (JavascriptExecutor) driver;
			boolean emailValid = (Boolean) js.executeScript("return arguments[0].checkValidity();", emailField);
			if (!emailValid) {
				return (String) js.executeScript("return arguments[0].validationMessage;", emailField);
			}

			boolean passwordValid = (Boolean) js.executeScript("return arguments[0].checkValidity();", passwordField);
			if (!passwordValid) {
				return (String) js.executeScript("return arguments[0].validationMessage;", passwordField);
			}

			return "No HTML5 validation message";
		} catch (Exception e) {
			return "Cannot check validation: " + e.getMessage();
		}
	}

	
	

	public boolean isEmailFormatValid() {
		try {
			
			String classAttribute = emailField.getAttribute("class");
			String value = emailField.getAttribute("value");
			boolean hasErrorClass = classAttribute != null && (classAttribute.contains("error")
					|| classAttribute.contains("invalid") || classAttribute.contains("is-invalid"));
			boolean looksInvalid = value != null && value.contains("@") && !value.contains(".") && value.length() > 3;
			return !hasErrorClass && !looksInvalid;

		} catch (Exception e) {
			return true; 
		}
	}

	public boolean isPasswordMasked() {
		try {
			String type = passwordInput.getAttribute("type");
			boolean isPasswordType = "password".equals(type);
			String value = passwordInput.getAttribute("value");
			//boolean hasValue = value != null && !value.isEmpty();
			String text = passwordInput.getText();
			return isPasswordType && (text.isEmpty() || text.equals("•".repeat(value.length())));
		} catch (Exception e) {
			return false;
		}
	}

	public WebElement getPasswordInput() {
		return passwordField;
	}

	public WebElement getEmailInput() {
		return emailField;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	public String getPasswordFieldType() {
		return passwordInput.getAttribute("type");
	}

	public void clearEmailField() {
		emailField.clear();
	}

	public void clearPasswordField() {
		passwordField.clear();
	}

	public void clickLoginWithoutEnteringData() {
		clearEmailField();
		clearPasswordField();
		clickLogin();
	}

	public boolean isLoginPageDisplayed() {
		 try {
		        return emailField.isDisplayed() && passwordField.isDisplayed();
		    } catch (Exception e) {
		        return false;
		    }
	}

	public void navigateToSignUp() {
		try {	
	       
	        WebElement signUpLink = driver.findElement(By.id("signup"));
	        waitUtils.waitForElementClickable(signUpLink);
	        signUpLink.click();
	    } catch (Exception e) {
	      	    	driver.get(config.getProperty("base.url") + "/signup");
	    }
	}
public boolean isSignUpLinkDisplayed() {
    try {
        WebElement signUpLink = driver.findElement(By.id("signup"));
        return signUpLink.isDisplayed();
    } catch (Exception e) {
        return false;
    }
}
	public ContactListPage login(String email, String password) {
		enterEmail(email);
		enterPassword(password);
		clickLogin();
		return null;
	}
}