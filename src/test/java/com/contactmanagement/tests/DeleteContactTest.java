package com.contactmanagement.tests;

import com.contactmanagement.base.TestBase;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.pages.DeleteContactPage;
import com.contactmanagement.pages.LoginPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class DeleteContactTest extends TestBase {

	private String contactName;
	@Test(priority = 1, description = "Delete first contact", enabled = true)
	public void testDeleteContact() {
		logger.info("Starting delete contact test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		ContactListPage contactList = new ContactListPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		logger.info("Waiting for contact list page to load");
		contactList.waitForPageToLoad();
		int countBefore = contactList.getContactCount();
		logger.info("Contacts count before deletion: {}", countBefore);
		System.out.println("Contacts before: " + countBefore);
		if (countBefore == 0) {
			System.out.println("No contacts to delete");
			return;
		}
		logger.info("Deleting first contact");
		contactList.deleteFirstContact();
		try {
			logger.info("Waiting for confirmation alert");
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			logger.info("Alert text: {}", alert.getText());
			System.out.println("Alert text: " + alert.getText());
			alert.accept();
			logger.info("Alert accepted");
		} catch (Exception e) {
			logger.error("Error handling alert: {}", e.getMessage());
		}

		int countAfter = contactList.getContactCount();
		logger.info("Contacts count after deletion: {}", countAfter);
		System.out.println("Contacts after: " + countAfter);
		Assert.assertTrue(countAfter < countBefore, "Contact should be deleted");
		logger.info("Delete contact test passed");
		System.out.println("Delete test passed!");
	}

	@Test(priority = 2, description = "Check delete confirmation", enabled = true)
	public void testDeleteConfirmation() {
		logger.info("Starting delete confirmation test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		ContactListPage contactList = new ContactListPage(driver);
		contactList.waitForPageToLoad();
		int countBefore = contactList.getContactCount();
		logger.info("Contacts count before test: {}", countBefore);
		System.out.println("Contacts before: " + countBefore);

		if (contactList.getContactCount() == 0) {
			logger.warn("No contacts available for deletion test");
			return;
		}
		  int originalCount = contactList.getContactCount();
		  logger.info("Original contact count: {}", originalCount);
			logger.info("Initiating contact deletion");
		contactList.deleteFirstContact();

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			logger.info("Waiting for confirmation dialog");
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			String alertText = alert.getText();
			logger.info("Confirmation dialog text: {}", alertText);
			System.out.println("Confirmation: " + alertText);
			alert.dismiss();
			logger.info("Delete operation canceled");
			System.out.println("Canceled delete");
			  contactList.waitForPageToLoad();
	            int countAfterCancel = contactList.getContactCount();
	        	logger.info("Contact count after cancel: {}", countAfterCancel);
	            Assert.assertEquals(countAfterCancel, originalCount, 
	                              "Contact count should remain same after canceling delete");
	            logger.info("Delete confirmation test passed");
	            System.out.println(" Delete confirmation works correctly - Test Passed!");
		} catch (Exception e) {
			logger.error("No confirmation dialog present: {}", e.getMessage());
			System.out.println("No confirmation dialog");
		}
		int countAfter = contactList.getContactCount();
		logger.info("Final contact count: {}", countAfter);
		System.out.println("Contacts after: " + countAfter);

	}
	@Test(priority = 3, description = "Verify contact stays deleted after refresh", enabled = true)
	public void testContactNoLongerAppearsAfterRefresh() {
		logger.info("Starting test: Contact persistence after deletion and refresh");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		ContactListPage contactList = new ContactListPage(driver);
		contactList.waitForPageToLoad();
		logger.info("Loading contact list page");
		this.contactName  = contactList.getFirstContactName();
		logger.info("First contact name: {}", contactName);
		int countBefore = contactList.getContactCount();
		logger.info("Contact count before deletion: {}", countBefore);
		System.out.println("Contact to delete: " + contactName);
		
		System.out.println("Count before: " + countBefore);
		if (countBefore == 0) {
			logger.warn("No contacts available for deletion test");
			return;
		}
		logger.info("Deleting contact: {}", contactName);
		contactList.deleteFirstContact();
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			logger.info("Waiting for delete confirmation alert");
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			alert.accept();
			logger.info("Delete confirmed");
		} catch (Exception e) {
			logger.error("Error handling delete confirmation: {}", e.getMessage());
		}
		logger.info("Returning to contact list");
		DeleteContactPage deletecontactpage=new DeleteContactPage(driver);
		deletecontactpage.clickReturn();
		
		contactList.waitForPageToLoad();

		int countAfter = contactList.getContactCount();
		boolean contactStillExists = contactList.isContactPresent(contactName);
		logger.info("Contact count after refresh: {}", countAfter);
		logger.info("Contact still exists after deletion: {}", contactStillExists);
		System.out.println("Count after refresh: " + countAfter);
		System.out.println("Contact still exists: " + contactStillExists);
		Assert.assertTrue(contactStillExists, "Deleted contact '" + contactName + "' should not appear after refresh");
		Assert.assertTrue(countAfter < countBefore, "Contact count should decrease after deletion");
		logger.info("Contact '{}' successfully removed and stays deleted after refresh!", contactName);
		System.out.println("Contact '" + contactName + "' successfully removed and stays deleted after refresh!");

	}
}