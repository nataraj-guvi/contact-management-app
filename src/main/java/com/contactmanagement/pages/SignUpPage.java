package com.contactmanagement.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.contactmanagement.utils.WaitUtils;

public class SignUpPage {
	public WebDriver driver;
	public WaitUtils waitUtils;

    @FindBy(id = "firstName")
     WebElement firstNameField;

    @FindBy(id = "lastName")
     WebElement lastNameField;

    @FindBy(id = "email")
     WebElement emailField;

    @FindBy(id = "password")
     WebElement passwordField;

    @FindBy(id = "submit")
     WebElement submitButton;
    
    @FindBy(id = "cancel")
     WebElement cancelButton;

    @FindBy(css = "[data-testid='error']")
     WebElement errorMessage;

    
    // Error message locators
    @FindBy(css = "[data-testid='error-firstName']") private WebElement firstNameError;
    @FindBy(css = "[data-testid='error-lastName']") private WebElement lastNameError;
    @FindBy(css = "[data-testid='error-email']") private WebElement emailError;
    @FindBy(css = "[data-testid='error-password']") private WebElement passwordError;
   
    @FindBy(css = "[data-testid='error-general']") private WebElement generalError;
    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public void enterFirstName(String firstName) {
        waitUtils.waitForElementVisible(firstNameField);
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        waitUtils.waitForElementVisible(lastNameField);
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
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

    public void clickSubmit() {
        waitUtils.waitForElementClickable(submitButton);
        submitButton.click();
    }
    public void clickCancel() {
        waitUtils.waitForElementClickable(cancelButton);
        cancelButton.click();
    }
    public String getErrorMessage() {
    	 try {
             waitUtils.waitForElementVisible(errorMessage, 3);
             return errorMessage.getText();
         } catch (Exception e) {
             return "No error message found";
         }
    }
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSignUpPageDisplayed() {
    	 try {
             return firstNameField.isDisplayed() && lastNameField.isDisplayed();
         } catch (Exception e) {
             return false;
         }
    }

    public void signUp(String firstName, String lastName, String email, String password) throws InterruptedException {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPassword(password);
      
        clickSubmit();
        clickCancel();
    }
    // Error message methods
    public boolean isFirstNameErrorDisplayed() {
        try {
            return firstNameError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isLastNameErrorDisplayed() {
        try {
            return lastNameError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isEmailErrorDisplayed() {
        try {
            return emailError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isPasswordErrorDisplayed() {
        try {
            return passwordError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isGeneralErrorDisplayed() {
        try {
            return generalError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public String getEmailErrorText() {
        try {
            return emailError.getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    public String getGeneralErrorText() {
        try {
            return generalError.getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    public boolean isEmailAlreadyExistsErrorDisplayed() {
        String errorText = getGeneralErrorText().toLowerCase();
        return errorText.contains("already exists") || errorText.contains("already in use");
    }
    
    public boolean isPasswordMismatchErrorDisplayed() {
        String errorText = getGeneralErrorText().toLowerCase();
        return errorText.contains("password") && errorText.contains("match");
    }
    
    public boolean isInvalidEmailErrorDisplayed() {
        String errorText = getEmailErrorText().toLowerCase();
        return errorText.contains("invalid") || errorText.contains("valid") || errorText.contains("format");
    }
    
}