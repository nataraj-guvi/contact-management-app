package com.contactmanagement.tests;

import com.aventstack.extentreports.Status;
import com.contactmanagement.base.TestBase;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.pages.AddContactPage;
import com.contactmanagement.pages.LoginPage;
import com.contactmanagement.reports.ExtentManager;
import com.contactmanagement.testdata.TestDataProvider;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTest extends TestBase {

	@Test(priority = 1, dataProvider = "AddContactData", dataProviderClass = TestDataProvider.class, description = "Verify adding contact with required fields", enabled = true)
	public void testAddContactWithRequiredFields(String firstName, String lastName, String email, String password,
			String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) {

		test = ExtentManager.getTest().createNode("Verify adding contact with required fields");
		try {
			logger.info("Logging in to the application");
			test.log(Status.INFO, "Logging in to the application");

			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed successfully");
			test.log(Status.INFO, "Login completed successfully");

			ContactListPage contactListPage = new ContactListPage(driver);
			logger.info("Navigating to add contact page");
			test.log(Status.INFO, "Navigating to add contact page");
			contactListPage.navigateToAddContact();

			AddContactPage addContactPage = new AddContactPage(driver);

			logger.info("Filling contact form with data from Excel: {} {}", firstName, lastName);
			test.log(Status.INFO, "Filling contact form with data: " + firstName + " " + lastName);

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

			logger.info("All contact fields filled, clicking submit");
			test.log(Status.INFO, "All contact fields filled, clicking submit");
			addContactPage.clickSubmit();
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			   try {
		            // Option 1: Wait for URL to contain contactList
		            wait.until(ExpectedConditions.urlContains("contactList"));
		            logger.info("Redirected to contact list page - URL check passed");
		        } catch (Exception e) {
		            // Option 2: If URL doesn't change, wait for contact list element
		            logger.info("URL didn't change, waiting for contact list element...");
		            wait.until(ExpectedConditions.visibilityOfElementLocated(
		                By.className("contactTable"))); // Adjust locator as needed
		            logger.info("Contact list element is visible");
		        }
			Assert.assertTrue(contactListPage.isContactListDisplayed(),
					"Should be redirected to contact list after successful addition");

			logger.info("Add contact with required fields test completed for: {} {}", firstName, lastName);
			test.log(Status.PASS,
					"Add contact with required fields test completed successfully for: " + firstName + " " + lastName);
			addContactPage.clickLogout();

		} catch (Exception e) {
			logger.error("Add contact with required fields test failed for {} {}: {}", firstName, lastName,
					e.getMessage(), e);
			test.log(Status.FAIL, "Add contact with required fields test failed for " + firstName + " " + lastName
					+ ": " + e.getMessage());
			throw e;
		} finally {
			extent.flush();
		}
	}
	
	@Test(priority = 2, dataProvider = "InvalidContactData", dataProviderClass = TestDataProvider.class, description = "Verify adding contact with missing required fields", enabled = true)
	public void testAddContactWithMissingRequiredFields(String firstName, String lastName, String email,
			String password, String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) throws Exception {

		test = ExtentManager.getTest().createNode("Verify adding contact with missing required fields");
		try {
			logger.info("Logging in to the application");
			test.log(Status.INFO, "Logging in to the application");

			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed successfully");
			test.log(Status.INFO, "Login completed successfully");

			ContactListPage contactListPage = new ContactListPage(driver);
			logger.info("Navigating to add contact page");
			test.log(Status.INFO, "Navigating to add contact page");
			contactListPage.navigateToAddContact();

			AddContactPage addContactPage = new AddContactPage(driver);

			logger.info("Filling form with missing/invalid data from Excel - First: '{}', Last: '{}', Email: '{}'",
					firstName, lastName, email);
			test.log(Status.INFO, "Testing with missing/invalid data - First: '" + firstName + "', Last: '" + lastName
					+ "', Email: '" + email + "'");
			addContactPage.enterFirstName(config.getProperty("missingfirstName"));
			addContactPage.enterLastName(config.getProperty("missinglastName"));
			addContactPage.enterBirthdate(birthdate);
			addContactPage.enterEmail(email);
			addContactPage.enterPhone(phone);
			addContactPage.enterStreet1(street1);
			addContactPage.enterStreet2(street2);
			addContactPage.enterCity(city);
			addContactPage.enterState(state);
			addContactPage.enterPostalCode(postalCode);
			addContactPage.enterCountry(country);

			logger.info("Submitting form with missing required fields");
			test.log(Status.INFO, "Submitting form with missing required fields");
			addContactPage.clickSubmit();
			Assert.assertTrue(addContactPage.isAddContactPageDisplayed(),
				    "Should remain on add contact page when required fields are missing");

			logger.info("Should remain on add contact page when required fields are missing");
			test.log(Status.PASS,"Should remain on add contact page when required fields are missing");
			addContactPage.clickLogout();

		} catch (Exception e) {
			logger.error("Add contact with missing required fields test failed: {}", e.getMessage(), e);
			test.log(Status.FAIL, "Add contact with missing required fields test failed: " + e.getMessage());
			throw e;
		} finally {
			extent.flush();
		}
	}

	
	@Test(priority = 3, dataProvider = "PhoneNumberValidation", dataProviderClass = TestDataProvider.class, description = "Verify phone field accepts only numeric input",enabled = true)
	public void testPhoneFieldNumericValidation(String firstName, String lastName, String email, String password,
			String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) {
		test = ExtentManager.getTest().createNode("Verify phone field accepts only numeric input");

		try {
			logger.info("Starting test: Phone field numeric validation with phone: {}", phone);
			test.log(Status.INFO, "Starting test: Phone field numeric validation with phone: " + phone);

			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed");
			test.log(Status.INFO, "Login completed");

			ContactListPage contactListPage = new ContactListPage(driver);
			logger.info("Navigating to add contact page");
			test.log(Status.INFO, "Navigating to add contact page");
			contactListPage.navigateToAddContact();

			AddContactPage addContactPage = new AddContactPage(driver);

			logger.info("Entering contact details with invalid phone number from Excel: {}", phone);
			test.log(Status.INFO, "Entering contact details with invalid phone number: " + phone);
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

			logger.info("Submitting form with Non-numeric phone number: {}", phone);
			test.log(Status.INFO, "Submitting form with Non-numeric phone number: " + phone);
			addContactPage.clickSubmit();
			Assert.assertTrue(addContactPage.isAddContactPageDisplayed(),
				    "Should remain on add contact page when required PhoneNumber fields are allowed for Numeric only");

			logger.info("Should remain on add contact page when required PhoneNumber fields are allowed for Numeric only");
			test.log(Status.PASS,"Should remain on add contact page when required PhoneNumber fields are allowed for Numeric only");
			addContactPage.clickLogout();
		} catch (Exception e) {
			logger.error("Phone field numeric validation test failed for phone {}: {}", phone, e.getMessage(), e);
			test.log(Status.FAIL,
					"Phone field numeric validation test failed for phone " + phone + ": " + e.getMessage());
			throw e;
		} finally {
			extent.flush();
		}
	}

	@Test(priority = 4, dataProvider = "duplicateContactData", dataProviderClass = TestDataProvider.class, description = "Verify adding duplicate contact details",enabled = true)
	public void testAddDuplicateContact(String firstName, String lastName, String email, String password,
			String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) {

		test = ExtentManager.getTest()
				.createNode("Verify adding duplicate contact details -" + firstName + " " + lastName);
		try {
			logger.info("Starting test: Add duplicate contact - {} {}", firstName, lastName);
			test.log(Status.INFO, "Starting test: Add duplicate contact - " + firstName + " " + lastName);

			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed");
			test.log(Status.INFO, "Login completed");

			ContactListPage contactListPage = new ContactListPage(driver);
			logger.info("Navigating to add contact page");
			test.log(Status.INFO, "Navigating to add contact page");
			contactListPage.navigateToAddContact();

			AddContactPage addContactPage = new AddContactPage(driver);

			logger.info("Entering duplicate contact details from Excel: {} {}", firstName, lastName);
			test.log(Status.INFO, "Entering duplicate contact details: " + firstName + " " + lastName);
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

			logger.info("Submitting duplicate contact: {} {}", firstName, lastName);
			test.log(Status.INFO, "Submitting duplicate contact: " + firstName + " " + lastName);
			addContactPage.clickSubmit();
			Assert.assertTrue(contactListPage.isContactListDisplayed(),
					"Should be redirected to contact list after duplicate contact successful addition");

			logger.info("Add contact list after duplicate contact fields test completed for: {} {}", firstName, lastName);
			test.log(Status.PASS,
					"Add contact list after duplicate contact fields test completed successfully for: " + firstName + " " + lastName);
			addContactPage.clickLogout();
			logger.info("Add duplicate contact test completed for: {} {}", firstName, lastName);

		} catch (Exception e) {
			logger.error("Add duplicate contact test failed for {} {}: {}", firstName, lastName, e.getMessage(), e);
			test.log(Status.FAIL,
					"Add duplicate contact test failed for " + firstName + " " + lastName + ": " + e.getMessage());
			throw e;
		} finally {
			extent.flush();
		}
	}
}