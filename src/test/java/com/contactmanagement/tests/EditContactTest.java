package com.contactmanagement.tests;


import com.aventstack.extentreports.Status;

import com.contactmanagement.base.TestBase;
import com.contactmanagement.pages.BasePage;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.pages.EditContactPage;

import com.contactmanagement.pages.LoginPage;
import com.contactmanagement.reports.ExtentManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class EditContactTest extends TestBase {
		private String generatePhoneNumber() {
		long timestamp = System.currentTimeMillis();
		return "987" + String.valueOf(timestamp).substring(6, 13);
	}

	protected static final Logger logger = LogManager.getLogger(BasePage.class);

	@Test(priority = 1, description = "Edit contact phone number with all fields")
	public void testEditContactPhoneNumber() {
		test = ExtentManager.getTest().createNode("Edit contact phone number with all fields");
		try {
			logger.info("Starting Phone Number Update Test");
			test.log(Status.INFO, "Starting Phone Number Update Test");
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed successfully");
			test.log(Status.INFO, "Login completed successfully");
			ContactListPage contactListPage = new ContactListPage(driver);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			logger.info("Loading contact list page");
			test.log(Status.INFO, "Loading contact list page");
			contactListPage.waitForPageToLoad();
			int contactCount = contactListPage.getContactCount();
			if (contactCount == 0) {
				logger.error("No contacts available for editing");
				test.log(Status.FAIL, "No contacts available for editing");
				Assert.fail("No contacts found to edit. Please add contacts first.");
			}
			logger.info("Found {} contact(s) in the list", contactCount);
			test.log(Status.INFO, "Found {} contact(s) in the list"+contactCount);
			String originalPhone = contactListPage.getFirstContactPhone();
			String contactName = contactListPage.getFirstContactName();
			logger.info("Target contact: '{}' | Current phone: '{}'", contactName, originalPhone);
			test.log(Status.INFO, "Target contact: '{}' "+contactName+" Current phone: '{}'"+originalPhone);
			logger.info("Clicking on contact to edit");
			test.log(Status.INFO, "Clicking on contact to edit");
			contactListPage.clickFirstContact();
			wait.until(ExpectedConditions.urlContains("edit"));
			logger.info("Edit page loaded successfully");
			test.log(Status.INFO, "Edit page loaded successfully");
			EditContactPage editPage = new EditContactPage(driver);
			Assert.assertTrue(editPage.isEditContactPageDisplayed(),
					"Edit contact page should be displayed with all required fields");
			logger.info("Edit page validation passed");
			test.log(Status.INFO, "Edit page validation passed");
			logger.info("Validating phone field accessibility");
			test.log(Status.INFO, "Validating phone field accessibility");
			Assert.assertTrue(editPage.isPhoneFieldDisplayed(), "Phone field should be visible and accessible");
			String currentPhoneInField = editPage.getCurrentPhoneValue();
			logger.info("Current phone value in edit field: '{}'", currentPhoneInField);
			test.log(Status.INFO, "Current phone value in edit field: '{}'"+currentPhoneInField);
			String newPhone = generatePhoneNumber();
			logger.info("Generated new phone number: '{}'", newPhone);
			test.log(Status.INFO, "Generated new phone number: '{}'"+ newPhone);
			logger.info("Clearing existing phone number...");
			test.log(Status.INFO, "Clearing existing phone number...");
			editPage.clearPhone();
			String clearedValue = editPage.getCurrentPhoneValue();
			logger.debug("Phone field value after clearing: '{}'", clearedValue);
			logger.info("Entering new phone number: '{}'", newPhone);
			test.log(Status.INFO, "Entering new phone number: '" + newPhone + "'");
			editPage.updatePhone(newPhone);
			String enteredPhone = editPage.getCurrentPhoneValue();
			logger.debug("Phone value after entering: '{}'", enteredPhone);
			Assert.assertEquals(enteredPhone, newPhone, "New phone number should be correctly entered in the field");
			logger.info("Phone number successfully entered in field");
			 test.log(Status.INFO, "Phone number successfully entered in field");
			logger.info("Submitting contact update form");
			test.log(Status.INFO, "Submitting contact update form");
			editPage.clickSubmit();
			try {
				wait.until(ExpectedConditions.or(ExpectedConditions.urlContains("contactList"),
						ExpectedConditions.urlContains("contactDetails")));
				logger.info("Form submitted and redirected successfully");
				test.log(Status.INFO, "Form submitted and redirected successfully");
			} catch (Exception e) {
				String currentUrl = driver.getCurrentUrl();
				logger.warn("Timeout waiting for redirect. Current URL: {}", currentUrl);
				 test.log(Status.WARNING, "Timeout waiting for redirect. Current URL: " + currentUrl);
				if (currentUrl.contains("edit")) {
					logger.error("Still on edit page - possible validation error");
					 test.log(Status.FAIL, "Still on edit page - possible validation error");
					Assert.fail("Form submission failed - remained on edit page");
				}
			}
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains("contactDetails")) {
				logger.info("Redirected to contact details page, navigating back to list");
				test.log(Status.INFO, "Redirected to contact details page, navigating back to list");
				editPage.clickReturn();
				wait.until(ExpectedConditions.urlContains("contactList"));
			} else if (currentUrl.contains("contactList")) {
				logger.info("Already on contact list page");
				test.log(Status.INFO, "Already on contact list page");
				
			} else {
				logger.warn("Unexpected URL after submission: {}", currentUrl);
				test.log(Status.WARNING, "Unexpected URL after submission: " + currentUrl);
				driver.get(driver.getCurrentUrl().replace(
						driver.getCurrentUrl().split("/")[driver.getCurrentUrl().split("/").length - 1],
						"contactList"));
			}
			logger.info("Verifying phone number update in contact list");
			test.log(Status.INFO, "Verifying phone number update in contact list");
			contactListPage.waitForPageToLoad();
			String updatedPhone = contactListPage.getFirstContactPhone();
			logger.info("Phone number in contact list after update: '{}'", updatedPhone);
			  test.log(Status.INFO, "Phone number in contact list after update: '" + updatedPhone + "'");
			Assert.assertNotEquals(updatedPhone, originalPhone,
					String.format("Phone number should be different from original. Original: '%s', Current: '%s'",
							originalPhone, updatedPhone));

			Assert.assertEquals(updatedPhone, newPhone, String.format(
					"Phone number should match the new value. Expected: '%s', Actual: '%s'", newPhone, updatedPhone));

			logger.info("Phone Number Update Test PASSED");
			test.log(Status.PASS, "Phone Number Update Test PASSED");
			logger.info("Successfully updated phone from '{}' to '{}'", originalPhone, updatedPhone);
			test.log(Status.INFO, "Successfully updated phone from '" + originalPhone + "' to '" + updatedPhone + "'");

		} catch (AssertionError e) {
			logger.error("Phone Number Update Test FAILED");
			test.log(Status.FAIL, "Phone Number Update Test FAILED: " + e.getMessage());
			logger.error("Assertion failed: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			logger.error("Phone Number Update Test FAILED");
			 test.log(Status.FAIL, "Phone Number Update Test FAILED: " + e.getMessage());
			logger.error("Unexpected error: {}", e.getMessage(), e);
			Assert.fail("Phone number update test failed due to unexpected error: " + e.getMessage());
		}
		finally {
	        extent.flush();
	    }
	}

	
	@Test(priority = 2, description = "Verify validation when removing last name during edit")
	
public void testValidationDuringEdit() {
		test = ExtentManager.getTest().createNode("Verify validation when removing last name during edit");
		try {
		logger.info("Starting validation during edit test");
		test.log(Status.INFO, "Starting validation during edit test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		test.log(Status.INFO, "Login completed successfully");
		ContactListPage contactListPage = new ContactListPage(driver);
		EditContactPage editPage = new EditContactPage(driver);
		logger.info("Loading contact list page");
		test.log(Status.INFO, "Loading contact list page");
		contactListPage.waitForPageToLoad();
		if (contactListPage.getContactCount() == 0) {
			System.out.println("No contacts found for testing validation");
			return;
		}
		logger.info("Clicking on contact to edit");
		 test.log(Status.INFO, "Clicking on contact to edit");
		contactListPage.clickFirstContact();
		String originalName = contactListPage.getFirstContactName();
		System.out.println("Testing validation for contact: " + originalName);

		wait.until(ExpectedConditions.urlContains("edit"));
		logger.info("Edit page loaded successfully");
		test.log(Status.INFO, "Edit page loaded successfully");
		try {
			boolean isEditContactPageDisplayed = editPage.isEditContactPageDisplayed();
			System.out.println("Is lastname field displayed: " + isEditContactPageDisplayed);
			logger.info("Edit page validation passed");
			test.log(Status.INFO, "Is edit contact page displayed: " + isEditContactPageDisplayed);
			String originalLastName = editPage.getLastNameValue();
			System.out.println("Original last name: " + originalLastName);
			logger.info("Original last name: {}", originalLastName);
			 test.log(Status.INFO, "Original last name: " + originalLastName);

		} catch (Exception e) {
			logger.error("Error checking edit page fields: {}", e.getMessage());
	        test.log(Status.WARNING, "Error checking edit page fields: " + e.getMessage());
			System.out.println("Error checking phone field: " + e.getMessage());
		}
		logger.info("Clearing last name field to trigger validation");
        test.log(Status.INFO, "Clearing last name field to trigger validation");
		editPage.clearLastName();

		String currentLastName = editPage.getLastNameValue();
		System.out.println("Last name after clearing: '" + currentLastName + "'");
		logger.info("Last name after clearing: '{}'", currentLastName);
	    test.log(Status.INFO, "Last name after clearing: '" + currentLastName + "'");

	    logger.info("Submitting contact update form");
		test.log(Status.INFO, "Submitting contact update form with empty last name");
		editPage.clickSubmit();
		logger.info("Clicking the Cancel Button");
        test.log(Status.INFO, "Clicking the Cancel Button");
		editPage.clickCancel();
		logger.info("Clicking the Cancel Button");
		wait.until(ExpectedConditions.urlContains("contactDetails"));
		logger.info("Form submitted and redirected successfully");
		 test.log(Status.INFO, "Redirected to contact list successfully");

		String currentName = contactListPage.getFirstContactName();
		System.out.println("Contact name after cancel: " + currentName);
		logger.info("Contact name after cancel: " + currentName);
		 test.log(Status.INFO, "Contact name after cancel: " + currentName);
		logger.info("Verifying " + currentName + "and " + originalName
				+ "Contact name should remain unchanged after failed edit");
		test.log(Status.INFO, "Verifying " + currentName + "and " + originalName+" contact name should remain unchanged after failed edit");
		Assert.assertEquals(currentName, originalName, "Contact name should remain unchanged after failed edit");
		 logger.info("Validation test passed - Changes were not saved");
	        test.log(Status.PASS, "Validation test passed - Changes were not saved");
		System.out.println(" Validation test passed - Changes were not saved");
		contactListPage.clickLogout();
		}catch (Exception e) {
	        logger.error("Validation during edit test failed with exception: {}", e.getMessage(), e);
	        test.log(Status.FAIL, "Validation during edit test failed with exception: " + e.getMessage());
	        throw e;
	    } finally {
	        extent.flush();
	    }
	}
}
	

