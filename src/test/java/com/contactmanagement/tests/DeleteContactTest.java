package com.contactmanagement.tests;

import com.contactmanagement.base.TestBase;
import com.aventstack.extentreports.Status;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.pages.DeleteContactPage;
import com.contactmanagement.pages.LoginPage;
import com.contactmanagement.reports.ExtentManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class DeleteContactTest extends TestBase {
	
	private String contactName;
	@Test(priority = 1, description = "Delete the contact", enabled = true)
	public void testDeleteContact() {
		test = ExtentManager.getTest().createNode("Delete the contact");
		try {
		test.log(Status.INFO, "Starting delete contact from the list");
		logger.info("Starting delete contact from the list");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		test.log(Status.INFO, "Login completed successfully");
		ContactListPage contactList = new ContactListPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		logger.info("Waiting for contact list page to load");
		test.log(Status.INFO, "Waiting for contact list page to load");
		contactList.waitForPageToLoad();
		int countBefore = contactList.getContactCount();
		logger.info("Contacts count before deletion: {}", countBefore);
		test.log(Status.INFO, "Contacts count before deletion: " +countBefore);
		System.out.println("Contacts before: " + countBefore);
		if (countBefore == 0) {
			logger.info("No contacts to delete");
			System.out.println("No contacts to delete");
			test.log(Status.WARNING, "No contacts to delete - test skipped");
			return;
		}
		logger.info("Deleting first contact");
	    test.log(Status.INFO, "Deleting first contact");
		contactList.deleteFirstContact();
		try {
			logger.info("Waiting for confirmation alert");
			test.log(Status.INFO, "Waiting for confirmation alert");
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			logger.info("Alert text: {}", alert.getText());
			test.log(Status.INFO, "Alert text: " + alert.getText());
			System.out.println("Alert text: " + alert.getText());
			alert.accept();
			logger.info("Alert accepted");
			 test.log(Status.INFO, "Alert accepted");
			} catch (Exception e) {
			logger.error("Error handling alert: {}", e.getMessage());
			 test.log(Status.WARNING, "Error handling alert: " + e.getMessage());
		}

		int countAfter = contactList.getContactCount();
		logger.info("Contacts count after deletion: {}", countAfter);
		test.log(Status.INFO, "Contacts count after deletion: " + countAfter);
		System.out.println("Contacts after: " + countAfter);
		Assert.assertTrue(countAfter < countBefore, "Contact should be deleted");
		logger.info("Delete contact test passed");
		test.log(Status.PASS, "Delete contact test passed");
		System.out.println("Delete test passed!");
		}
		catch (Exception e) {
	        logger.error("Delete contact test failed with exception: {}", e.getMessage(), e);
	        test.log(Status.FAIL, "Delete contact test failed with exception: " + e.getMessage());
	        throw e;
	    } finally {
	        extent.flush();
	    }
	}

	@Test(priority = 2, description = "Check delete confirmation", enabled = true)
	public void testDeleteConfirmation() throws Exception {
		test = ExtentManager.getTest().createNode("Verify delete confirmation dialog");
		try {
		logger.info("Starting delete confirmation test");
		test.log(Status.INFO, "Starting delete confirmation test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		test.log(Status.INFO, "Login completed successfully");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("contactList"));
		ContactListPage contactList = new ContactListPage(driver);
		contactList.waitForPageToLoad();
		  
		int countBefore = contactList.getContactCount();
		logger.info("Contacts count before test: {}", countBefore);
		test.log(Status.INFO, "Contacts count before test: " + countBefore);
		System.out.println("Contacts before: " + countBefore);

		if (contactList.getContactCount() == 0) {
			logger.warn("No contacts available for deletion test");
			test.log(Status.WARNING, "No contacts available for deletion test - test skipped");
			return;
		}
		  int originalCount = contactList.getContactCount();
		  logger.info("Original contact count: {}", originalCount);
		  test.log(Status.INFO, "Original contact count: " + originalCount);
		  System.out.println("Contacts originalCount: " + originalCount);
			logger.info("Initiating contact deletion");
			test.log(Status.INFO, "Initiating contact deletion");
			contactList.deleteFirstContact();

		try {
			
			logger.info("Waiting for confirmation dialog");
			test.log(Status.INFO, "Waiting for confirmation dialog");
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			String alertText = alert.getText();
			logger.info("Confirmation dialog text: {}", alertText);
			test.log(Status.INFO, "Confirmation dialog text: " + alertText);
			System.out.println("Confirmation: " + alertText);
			alert.dismiss();
			logger.info("Delete operation canceled");
			test.log(Status.INFO, "Delete operation canceled");
			System.out.println("Canceled delete");
			contactList.clickReturn();
			  contactList.waitForPageToLoad();
	            int countAfterCancel = contactList.getContactCount();
	            System.out.println(" After Cancel Count"+countAfterCancel);
	        	logger.info("Contact count after cancel: {}", countAfterCancel);
	            Assert.assertEquals(countAfterCancel, originalCount, 
	                              "Contact count should remain same after canceling delete");
	            logger.info("Delete confirmation test passed");
	            test.log(Status.INFO, "Contact count after cancel: " + countAfterCancel);
	            logger.info("Delete confirmation test passed");
	            test.log(Status.PASS, "Delete confirmation test passed");
	            System.out.println(" Delete confirmation works correctly - Test Passed!");
		} catch (Exception e) {
			logger.error("No confirmation dialog present: {}", e.getMessage());
			test.log(Status.FAIL, "No confirmation dialog present: " + e.getMessage());
			System.out.println("No confirmation dialog");
		}
		int countAfter = contactList.getContactCount();
		logger.info("Final contact count: {}", countAfter);
		test.log(Status.INFO, "Final contact count: " + countAfter);
		System.out.println("Contacts after: " + countAfter);
		}
		catch (Exception e) {
	        logger.error("Delete confirmation test failed with exception: {}", e.getMessage(), e);
	        test.log(Status.FAIL, "Delete confirmation test failed with exception: " + e.getMessage());
	        throw e;
	    } finally {
	        extent.flush();
	    }

	}
	@Test(priority = 3, description = "Verify contact stays deleted after refresh", enabled = true)
	
public void testContactNoLongerAppearsAfterRefresh() {
		test = ExtentManager.getTest().createNode("Verify contact stays deleted after refresh");
		try {
		logger.info("Starting test: Contact persistence after deletion and refresh");
		test.log(Status.INFO, "Starting test: Contact persistence after deletion and refresh");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		test.log(Status.INFO, "Login completed successfully");
		ContactListPage contactList = new ContactListPage(driver);
		contactList.waitForPageToLoad();
		logger.info("Loading contact list page");
		test.log(Status.INFO, "Loading contact list page");
		this.contactName  = contactList.getFirstContactName();
		logger.info("First contact name: {}", contactName);
		test.log(Status.INFO, "First contact name: " + contactName);
		int countBefore = contactList.getContactCount();
		logger.info("Contact count before deletion: {}", countBefore);
		test.log(Status.INFO, "Contact count before deletion: " + countBefore);
		System.out.println("Contact to delete: " + contactName);
		
		System.out.println("Count before: " + countBefore);
		if (countBefore == 0) {
			logger.warn("No contacts available for deletion test");
			test.log(Status.WARNING, "No contacts available for deletion test - test skipped");
			return;
		}
		logger.info("Deleting contact: {}", contactName);
		test.log(Status.INFO, "Deleting contact: " + contactName);
		contactList.deleteFirstContact();
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			logger.info("Waiting for delete confirmation alert");
			test.log(Status.INFO, "Waiting for delete confirmation alert");
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			alert.accept();
			logger.info("Delete confirmed");
			test.log(Status.INFO, "Delete confirmed");
			
		} catch (Exception e) {
			logger.error("Error handling delete confirmation: {}", e.getMessage());
			test.log(Status.WARNING, "Error handling delete confirmation: " + e.getMessage());
		}
		logger.info("Returning to contact list");
		test.log(Status.INFO, "Returning to contact list");
		DeleteContactPage deletecontactpage=new DeleteContactPage(driver);
		deletecontactpage.clickReturn();
		
		contactList.waitForPageToLoad();

		int countAfter = contactList.getContactCount();
		boolean contactStillExists = contactList.isContactPresent(contactName);
		logger.info("Contact count after refresh: {}", countAfter);
		 test.log(Status.INFO, "Contact count after refresh: " + countAfter);
		logger.info("Contact still exists after deletion: {}", contactStillExists);
		test.log(Status.INFO, "Contact still exists after deletion: " + contactStillExists);
		System.out.println("Count after refresh: " + countAfter);
		System.out.println("Contact still exists: " + contactStillExists);
		Assert.assertTrue(contactStillExists, "Deleted contact '" + contactName + "' should not appear after refresh");
		Assert.assertTrue(countAfter < countBefore, "Contact count should decrease after deletion");
		logger.info("Contact '{}' successfully removed and stays deleted after refresh!", contactName);
		 test.log(Status.PASS, "Contact '" + contactName + "' successfully removed and stays deleted after refresh!");
		System.out.println("Contact '" + contactName + "' successfully removed and stays deleted after refresh!");
		}
		catch (Exception e) {
	        logger.error("Contact persistence test failed with exception: {}", e.getMessage(), e);
	        test.log(Status.FAIL, "Contact persistence test failed with exception: " + e.getMessage());
	        throw e;
	    } finally {
	        extent.flush();
	    }
	}
}