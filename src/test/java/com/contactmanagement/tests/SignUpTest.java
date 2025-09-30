package com.contactmanagement.tests;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.contactmanagement.base.TestBase;

import com.contactmanagement.pages.AddContactPage;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.pages.LoginPage;
import com.contactmanagement.pages.SignUpPage;
import com.contactmanagement.testdata.TestDataProvider;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUpTest extends TestBase {
	 private static final Logger logger = LogManager.getLogger(SignUpTest.class);
	@Test(priority = 1, dataProvider = "validContactData", dataProviderClass = TestDataProvider.class, description = "Add contact with valid details - should succeed", enabled = true)
	public void testAddContactWithValidDetails(String firstName, String lastName, String email, String password,
			String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) {
		
		  logger.info("Starting testSignUpWithValidInputs for user: {} {}", firstName, lastName);
	        logger.debug("Test data - Email: {}, Password length: {}", email, password.length());
	       
	        logger.info("Navigating to signup page");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.navigateToSignUp();
		 logger.debug("Successfully navigated to signup page");
		 logger.info("Filling signup form with provided data");
		SignUpPage signUpPage = new SignUpPage(driver);

		try {
			signUpPage.signUp(firstName, lastName, email, password);
			  logger.debug("Signup form submitted successfully");
		} catch (InterruptedException e) {
			logger.error("Signup process interrupted: {}", e.getMessage());
			e.printStackTrace();
		}
		String currentUrl = driver.getCurrentUrl();
		logger.info("Current URL after signup: {}", currentUrl);
		Assert.assertTrue(currentUrl.contains("contactList"),
				"Should be redirected to contact list after successful signup");
		ContactListPage contactListPage = new ContactListPage(driver);
		contactListPage.navigateToAddContact();
		 logger.info("Verifying redirection to Contactlist page");
		AddContactPage addContactPage = new AddContactPage(driver);
		 logger.info("Verifying redirection to AddContact page");
		Assert.assertTrue(addContactPage.isAddContactPageDisplayed(), "Should be on add contact page");
		logger.info("Filling contact details");
		addContactPage.enterFirstName(firstName);
		addContactPage.enterLastName(lastName);
		addContactPage.enterBirthdate(birthdate);
		addContactPage.enterEmail(email);
		addContactPage.enterPhone(phone);
		addContactPage.enterStreet1(street1);
		addContactPage.enterStreet2(street2);
		addContactPage.enterCity(city);
		addContactPage.enterState(state);
		addContactPage.enterPostalCode(postalCode);
		addContactPage.enterCountry(country);
		logger.info("Submitting contact form");
		System.out.println("About to submit contact form...");
		addContactPage.clickSubmit();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		logger.info("Waiting for redirect to contact list");
		wait.until(ExpectedConditions.urlContains("contactList"));
		Assert.assertTrue(contactListPage.isContactListDisplayed(),
				"Should return to contact list after adding contact");
		logger.info("Initiating logout");
		contactListPage.clickLogout();
		logger.info("Signup and contact addition test completed successfully");
	}

	@Test(priority = 2, dataProvider = "invalidContactData", dataProviderClass = TestDataProvider.class, description = "Attempt registration with invalid data - should fail", enabled = true)
	public void testRegistrationWithInvalidData(String firstName, String lastName, String email, String password,
			String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) {
		logger.info("Starting registration with invalid data test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.navigateToSignUp();
		logger.info("Navigated to signup page");
		SignUpPage signUpPage = new SignUpPage(driver);
		try {
			logger.info("Attempting signup with invalid data");
			signUpPage.signUp(firstName, lastName, email, password);
		} catch (InterruptedException e) {
			logger.error("Signup process interrupted: {}", e.getMessage());
			e.printStackTrace();
		}

		String currentUrl = driver.getCurrentUrl();
		logger.info("Current URL after invalid signup attempt: {}", currentUrl);

		boolean shouldFail = currentUrl.contains("signup") || currentUrl.contains("error")
				|| !currentUrl.contains("contactList");
		Assert.assertTrue(shouldFail, "Registration with invalid data should fail and not redirect to contact list");
		try {
			WebElement errorElement = driver.findElement(By.cssSelector(".error, .alert-danger"));
			String errorMessage = errorElement.getText();
			logger.info("Error message displayed: {}", errorMessage);
			System.out.println("Error message: " + errorElement.getText());
		} catch (Exception e) {
			logger.info("No error element found, which may be expected behavior");
		}
		logger.info("Invalid registration test completed");
	}

}
