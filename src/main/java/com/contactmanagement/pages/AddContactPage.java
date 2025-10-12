package com.contactmanagement.pages;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddContactPage extends BasePage {
    
   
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
    
  
     
    @FindBy(css = ".error-message")
    private WebElement errorMessage;
    
    @FindBy(css = ".success-message")
    private WebElement successMessage;
    
    @FindBy(id = "firstName-error")
    private WebElement firstNameError;
    
    @FindBy(id = "lastName-error")
    private WebElement lastNameError;
    
    @FindBy(id = "email-error")
    private WebElement emailError;

    @FindBy(id = "logout")
    private WebElement logoutButton;
    public AddContactPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    public void enterFirstName(String firstName) {
        waitForElement(firstNameField).clear();
        firstNameField.sendKeys(firstName);
        logger.info("Entered first name: " + firstName);
    }

    public void enterLastName(String lastName) {
        waitForElement(lastNameField).clear();
        lastNameField.sendKeys(lastName);
        logger.info("Entered last name: " + lastName);
    }

    public void enterBirthdate(String birthdate) {
        waitForElement(birthdateField).clear();
        birthdateField.sendKeys(birthdate);
        logger.info("Entered birthdate: " + birthdate);
    }

    public void enterEmail(String email) {
        waitForElement(emailField).clear();
        emailField.sendKeys(email);
        logger.info("Entered email: " + email);
    }

    public void enterPhone(String phone) {
        waitForElement(phoneField).clear();
        phoneField.sendKeys(phone);
        logger.info("Entered phone: " + phone);
    }

    public void enterStreet1(String street1) {
        waitForElement(street1Field).clear();
        street1Field.sendKeys(street1);
        logger.info("Entered street1: " + street1);
    }

    public void enterStreet2(String street2) {
        waitForElement(street2Field).clear();
        street2Field.sendKeys(street2);
        logger.info("Entered street2: " + street2);
    }

    public void enterCity(String city) {
        waitForElement(cityField).clear();
        cityField.sendKeys(city);
        logger.info("Entered city: " + city);
    }

    public void enterState(String state) {
        waitForElement(stateField).clear();
        stateField.sendKeys(state);
        logger.info("Entered state: " + state);
    }

    public void enterPostalCode(String postalCode) {
        waitForElement(postalCodeField).clear();
        postalCodeField.sendKeys(postalCode);
        logger.info("Entered postal code: " + postalCode);
    }

    public void enterCountry(String country) {
        waitForElement(countryField).clear();
        countryField.sendKeys(country);
        logger.info("Entered country: " + country);
    }

    
    public void clickSubmit() {
        waitForElement(submitButton).click();
        logger.info("Clicked submit button");
    }

    public void clickLogout() {
        waitForElement(logoutButton).click();
        logger.info("Clicked logout button");
    }
    public String getPhoneFieldValue() {
        return waitForElement(phoneField).getAttribute("value");
    }
    
    public void clearFirstName() {
        waitForElement(firstNameField).clear();
        logger.info("Cleared first name field");
    }

    public void clearLastName() {
        waitForElement(lastNameField).clear();
        logger.info("Cleared last name field");
    }

    public void clearEmail() {
        waitForElement(emailField).clear();
        logger.info("Cleared email field");
    }

    public void clearPhone() {
        waitForElement(phoneField).clear();
        logger.info("Cleared phone field");
    }
//       
    public boolean isAddContactPageDisplayed() {
        try {
            return waitForElement(firstNameField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return waitForElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getSuccessMessage() {
        try {
            return waitForElement(successMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getFirstNameError() {
        try {
            return waitForElement(firstNameError).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getLastNameError() {
        try {
            return waitForElement(lastNameError).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getEmailError() {
        try {
            return waitForElement(emailError).getText();
        } catch (Exception e) {
            return "";
        }
    }

    

    public void fillContactForm(String firstName, String lastName, String birthdate, 
                               String email, String phone, String street1, String street2,
                               String city, String state, String postalCode, String country) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterBirthdate(birthdate);
        enterEmail(email);
        enterPhone(phone);
        enterStreet1(street1);
        enterStreet2(street2);
        enterCity(city);
        enterState(state);
        enterPostalCode(postalCode);
        enterCountry(country);
        logger.info("Completed filling contact form for: " + firstName + " " + lastName);
    }

    
    public boolean isFormCleared() {
        return firstNameField.getAttribute("value").isEmpty() && 
               lastNameField.getAttribute("value").isEmpty();
    }
    
    public boolean isPhoneFieldNumericOnly() {
        String phoneValue = getPhoneFieldValue();
        String cleanedValue = phoneValue.replaceAll("[\\s\\-\\(\\)\\+]", "");
        return cleanedValue.matches("\\d*");
    }
    public String generateRandomBirthdate() {
        Random random = new Random();
        int year = 1980 + random.nextInt(20);
        int month = random.nextInt(12) + 1;  
        int day = random.nextInt(28) + 1;   
        
        return String.format("%d-%02d-%02d", year, month, day);
        
    }
    
    public boolean hasValidationErrors() {
        try {
            // Method 1: Check for visible error messages
            List<WebElement> errorElements = driver.findElements(
                By.cssSelector(".error, .alert-danger, .text-danger, .validation-error, [class*='error']")
            );
            
            for (WebElement error : errorElements) {
                if (error.isDisplayed()) {
                    return true;
                }
            }
            boolean hasHTML5Validation = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("return Array.from(document.querySelectorAll('input, select, textarea'))" +
                                 ".some(element => !element.validity.valid);");
                
                if (hasHTML5Validation) {
                	return true;
                }
                    String currentUrl = driver.getCurrentUrl();
                    if (currentUrl.contains("addContact") || currentUrl.contains("contact/add")) {
                        return true; // Still on add contact page, likely due to validation errors
                    }
                    
                    return false;
                    
                } catch (Exception e) {
                    System.err.println("Error checking validation errors: " + e.getMessage());
                    return false;
                }
            }

}

   
