package com.contactmanagement.tests;

import com.contactmanagement.base.TestBase;
import com.contactmanagement.pages.BasePage;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.pages.EditContactPage;

import com.contactmanagement.pages.LoginPage;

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

	@Test(priority = 1, description = "Edit contact phone number successfully")
	public void testEditContactPhoneNumber() {
		try {
			logger.info("========== Starting Phone Number Update Test ==========");
			logger.info("Logging in to the application");
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed successfully");
			ContactListPage contactListPage = new ContactListPage(driver);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			logger.info("Loading contact list page");
			contactListPage.waitForPageToLoad();
			int contactCount = contactListPage.getContactCount();
			if (contactCount == 0) {
				logger.error("No contacts available for editing");
				Assert.fail("No contacts found to edit. Please add contacts first.");
			}
			logger.info("Found {} contact(s) in the list", contactCount);
			String originalPhone = contactListPage.getFirstContactPhone();
			String contactName = contactListPage.getFirstContactName();
			logger.info("Target contact: '{}' | Current phone: '{}'", contactName, originalPhone);
			logger.info("Clicking on contact to edit");
			contactListPage.clickFirstContact();
			wait.until(ExpectedConditions.urlContains("edit"));
			logger.info("Edit page loaded successfully");
			EditContactPage editPage = new EditContactPage(driver);
			Assert.assertTrue(editPage.isEditContactPageDisplayed(),
					"Edit contact page should be displayed with all required fields");
			logger.info("Edit page validation passed");
			logger.info("Validating phone field accessibility");
			Assert.assertTrue(editPage.isPhoneFieldDisplayed(), "Phone field should be visible and accessible");
			String currentPhoneInField = editPage.getCurrentPhoneValue();
			logger.info("Current phone value in edit field: '{}'", currentPhoneInField);
			String newPhone = generatePhoneNumber();
			logger.info("Generated new phone number: '{}'", newPhone);
			logger.info("Clearing existing phone number...");
			editPage.clearPhone();
			String clearedValue = editPage.getCurrentPhoneValue();
			logger.debug("Phone field value after clearing: '{}'", clearedValue);
			logger.info("Entering new phone number: '{}'", newPhone);
			editPage.updatePhone(newPhone);
			String enteredPhone = editPage.getCurrentPhoneValue();
			logger.debug("Phone value after entering: '{}'", enteredPhone);
			Assert.assertEquals(enteredPhone, newPhone, "New phone number should be correctly entered in the field");
			logger.info("Phone number successfully entered in field");
			logger.info("Submitting contact update form");
			editPage.clickSubmit();
			try {
				wait.until(ExpectedConditions.or(ExpectedConditions.urlContains("contactList"),
						ExpectedConditions.urlContains("contactDetails")));
				logger.info("Form submitted and redirected successfully");
			} catch (Exception e) {
				String currentUrl = driver.getCurrentUrl();
				logger.warn("Timeout waiting for redirect. Current URL: {}", currentUrl);
				if (currentUrl.contains("edit")) {
					logger.error("Still on edit page - possible validation error");
					Assert.fail("Form submission failed - remained on edit page");
				}
			}
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains("contactDetails")) {
				logger.info("Redirected to contact details page, navigating back to list");
				editPage.clickReturn();
				wait.until(ExpectedConditions.urlContains("contactList"));
			} else if (currentUrl.contains("contactList")) {
				logger.info("Already on contact list page");
			} else {
				logger.warn("Unexpected URL after submission: {}", currentUrl);
				driver.get(driver.getCurrentUrl().replace(
						driver.getCurrentUrl().split("/")[driver.getCurrentUrl().split("/").length - 1],
						"contactList"));
			}
			logger.info("Verifying phone number update in contact list");
			contactListPage.waitForPageToLoad();
			String updatedPhone = contactListPage.getFirstContactPhone();
			logger.info("Phone number in contact list after update: '{}'", updatedPhone);
			Assert.assertNotEquals(updatedPhone, originalPhone,
					String.format("Phone number should be different from original. Original: '%s', Current: '%s'",
							originalPhone, updatedPhone));

			Assert.assertEquals(updatedPhone, newPhone, String.format(
					"Phone number should match the new value. Expected: '%s', Actual: '%s'", newPhone, updatedPhone));

			logger.info("========== Phone Number Update Test PASSED ==========");
			logger.info("Successfully updated phone from '{}' to '{}'", originalPhone, updatedPhone);

		} catch (AssertionError e) {
			logger.error("==========  Phone Number Update Test FAILED ==========");
			logger.error("Assertion failed: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			logger.error("========== Phone Number Update Test FAILED ==========");
			logger.error("Unexpected error: {}", e.getMessage(), e);
			Assert.fail("Phone number update test failed due to unexpected error: " + e.getMessage());
		}
	}

	@Test(priority = 2, description = "Verify validation when removing last name during edit")
	public void testValidationDuringEdit() {
		logger.info("Logging in to the application");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");

		ContactListPage contactListPage = new ContactListPage(driver);
		EditContactPage editPage = new EditContactPage(driver);
		logger.info("Loading contact list page");
		contactListPage.waitForPageToLoad();
		if (contactListPage.getContactCount() == 0) {
			System.out.println("No contacts found for testing validation");
			return;
		}
		logger.info("Clicking on contact to edit");
		contactListPage.clickFirstContact();
		String originalName = contactListPage.getFirstContactName();
		System.out.println("Testing validation for contact: " + originalName);

		wait.until(ExpectedConditions.urlContains("edit"));
		logger.info("Edit page loaded successfully");
		try {
			boolean isEditContactPageDisplayed = editPage.isEditContactPageDisplayed();
			System.out.println("Is lastname field displayed: " + isEditContactPageDisplayed);
			logger.info("Edit page validation passed");
			String originalLastName = editPage.getLastNameValue();
			System.out.println("Original last name: " + originalLastName);

		} catch (Exception e) {
			System.out.println("Error checking phone field: " + e.getMessage());
		}

		editPage.clearLastName();

		String currentLastName = editPage.getLastNameValue();
		System.out.println("Last name after clearing: '" + currentLastName + "'");
		logger.info("Last name after clearing: " + currentLastName + "'");

		editPage.clickSubmit();
		logger.info("Submitting contact update form");
		editPage.clickCancel();
		logger.info("Clicking the Cancel Button");
		wait.until(ExpectedConditions.urlContains("contactDetails"));
		logger.info("Form submitted and redirected successfully");

		String currentName = contactListPage.getFirstContactName();
		System.out.println("Contact name after cancel: " + currentName);
		logger.info("Contact name after cancel: " + currentName);

		logger.info("Verifying " + currentName + "and " + originalName
				+ "Contact name should remain unchanged after failed edit");
		Assert.assertEquals(currentName, originalName, "Contact name should remain unchanged after failed edit");
		System.out.println(" Validation test passed - Changes were not saved");
	}
}
