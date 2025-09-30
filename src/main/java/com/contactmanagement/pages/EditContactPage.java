package com.contactmanagement.pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;



public class EditContactPage extends BasePage {
   

    @FindBy(id = "firstName")
    private WebElement firstNameField;

    @FindBy(id = "lastName")
    private WebElement lastNameField;

    @FindBy(id = "birthdate")
    private WebElement birthdateField;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "phone")
    private WebElement phoneField;

    @FindBy(id = "street1")
    private WebElement street1Field;

    @FindBy(id = "street2")
    private WebElement street2Field;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "stateProvince")
    private WebElement stateField;

    @FindBy(id = "postalCode")
    private WebElement postalCodeField;

    @FindBy(id = "country")
    private WebElement countryField;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(css = "[data-testid='error']")
    private WebElement errorMessage;
    
    @FindBy(css = ".error, .alert-danger, .text-danger") // General error elements
    private List<WebElement> errorMessages;
    
    @FindBy(id = "edit-contact")
    private WebElement EditButton;
    @FindBy(id = "lastName-error") // Error message element for last name
    private WebElement lastNameError;
    
    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(id = "return")
    private WebElement returnButton;

    public EditContactPage(WebDriver driver) {
    	super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clearFirstName() {
        waitUtils.waitForElementVisible(firstNameField);
        firstNameField.clear();
    }

    public void enterFirstName(String firstName) {
        firstNameField.sendKeys(firstName);
    }

    public void clearLastName() {
        lastNameField.clear();
    }

    public void enterLastName(String lastName) {
        lastNameField.sendKeys(lastName);
    }

    public void enterBirthdate(String birthdate) {
        birthdateField.clear();
        birthdateField.sendKeys(birthdate);
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

//    public void updatePhone(String phone) {
//        phoneField.clear();
//        phoneField.sendKeys(phone);
//    }

    public void enterStreet1(String street1) {
        street1Field.clear();
        street1Field.sendKeys(street1);
    }

    public void enterStreet2(String street2) {
        street2Field.clear();
        street2Field.sendKeys(street2);
    }

    public void enterCity(String city) {
        cityField.clear();
        cityField.sendKeys(city);
    }

    public void enterState(String state) {
        stateField.clear();
        stateField.sendKeys(state);
    }

    public void enterPostalCode(String postalCode) {
        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
    }

    public void clearEmail() {
        waitForElement(emailField).clear();
        logger.info("Cleared email field");
    }

    public void enterCountry(String country) {
        countryField.clear();
        countryField.sendKeys(country);
    }

    public void clickSubmit() {
        waitUtils.waitForElementClickable(submitButton);
        submitButton.click();
    }

    public void clickCancel() {
        waitUtils.waitForElementClickable(cancelButton);
        cancelButton.click();
    }

    public void clickReturn() {
        waitUtils.waitForElementClickable(returnButton);
        returnButton.click();
    }

    public String getErrorMessage() {
        waitUtils.waitForElementVisible(errorMessage);
        return errorMessage.getText();
    }

    public boolean isEditContactPageDisplayed() {
        return firstNameField.isDisplayed() && lastNameField.isDisplayed();
    }
    protected WebElement waitForElement(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    public String getFirstName() {
        return firstNameField.getAttribute("value");
    }

   
    public String getLastNameValue() {
        return lastNameField.getAttribute("value");
    }
    
    public String getLastNameError() {
        try {
            return waitForElement(lastNameError).getText();
        } catch (Exception e) {
            // If specific error element not found, check general error messages
            for (WebElement error : errorMessages) {
                if (error.isDisplayed() && !error.getText().isEmpty()) {
                    return error.getText();
                }
            }
            return "";
        }
    }
    
    
    public boolean isPhoneFieldDisplayed() {
    	   try {
               return phoneField.isDisplayed();
           } catch (Exception e) {
               return false;
           }
        }
    
    
    public String getCurrentPhoneValue() {
    	   try {
    	        WebElement visiblePhoneField = waitForElement(phoneField);
    	        String phoneValue = visiblePhoneField.getAttribute("value");
    	        logger.debug("Retrieved phone value: '{}'", phoneValue);
    	        
    	        return phoneValue != null ? phoneValue : "";
    	        
    	    } catch (Exception e) {
    	        logger.error("Failed to get phone field value: {}", e.getMessage());
    	        return ""; 
    	    }
    }

    public void clearPhone() {
        waitForElement(phoneField).clear();
        logger.info("Cleared phone field");
    }
    
    public void updatePhoneWithJavaScript(String phone) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", phoneField, phone);
        logger.info("Updated phone using JavaScript to: {}", phone);
    }
    
    public void updatePhone(String phone) {
        // Instead of clear(), use select-all + replace approach
        phoneField.click();
        phoneField.sendKeys(Keys.chord(Keys.CONTROL, "a")); // Select all text
        phoneField.sendKeys(phone); // Replace with new number
        logger.info("Updated phone to: {}", phone);
    }
    // ENHANCED UPDATE: Clear only phone field safely
    public void updatePhoneSafely(String phone) {
        // First, verify other fields are intact
        String currentFirstName = getFirstName();
        String currentLastName = getLastNameValue();
        
        // Clear and update phone
        clearPhone();
        updatePhone(phone);
        
        // Verify other fields weren't affected
        String newFirstName = getFirstName();
        String newLastName = getLastNameValue();
        if (!currentFirstName.equals(newFirstName) || !currentLastName.equals(newLastName)) {
            logger.warn("Other fields were affected during phone update!");
            // Restore values if needed
            if (!currentFirstName.equals(newFirstName)) {
                enterFirstName(currentFirstName);
            }
            if (!currentLastName.equals(newLastName)) {
                enterLastName(currentLastName);
            }
        }
    }
    
    public void clearPhoneSafely() {
        // Use JavaScript to clear instead of WebElement.clear()
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = '';", phoneField);
        logger.info("Cleared phone field safely using JavaScript");
    }
}
