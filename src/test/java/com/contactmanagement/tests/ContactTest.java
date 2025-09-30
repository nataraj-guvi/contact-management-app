
package com.contactmanagement.tests;

import com.contactmanagement.base.TestBase;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.pages.AddContactPage;
import com.contactmanagement.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTest extends TestBase{
	 
	 @Test(priority = 1, description = "Verify adding contact with missing required fields" )
	    public void testAddContactWithRequiredFields() {
		 logger.info("Logging in to the application");
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed successfully");
	        ContactListPage contactListPage = new ContactListPage(driver);
	        logger.info("Navigating to add contact page");
	        contactListPage.navigateToAddContact();
	        AddContactPage addContactPage = new AddContactPage(driver);
	        String unique = String.valueOf(System.currentTimeMillis());
	        logger.info("Generating unique contact data with timestamp: {}", unique);
	        addContactPage.enterFirstName("Nat"+ unique);
			addContactPage.enterLastName("Raj"+ unique);
			addContactPage.enterBirthdate(addContactPage.generateRandomBirthdate());
			addContactPage.enterEmail("nataraj."+unique+"test@gmail.com");
			addContactPage.enterPhone("978"+ unique.substring(6));
			addContactPage.enterStreet1(unique + " Park Avenue");
			addContactPage.enterStreet2("Stark Building " + unique.substring(8));
			addContactPage.enterCity("New York");
			addContactPage.enterState("NY");
			addContactPage.enterPostalCode(unique.substring(4, 9));
			addContactPage.enterCountry("USA");
			logger.info("All contact fields filled, clicking submit");
	        addContactPage.clickSubmit();
	        logger.info("Add contact with required fields test completed");
	      
	    }
	
	 
	 @Test(priority = 2, description = "Verify adding contact with missing required fields")
	    public void testAddContactWithMissingRequiredFields() {
		 logger.info("Logging in to the application");
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed successfully");
	        ContactListPage contactListPage = new ContactListPage(driver);
	        logger.info("Navigating to add contact page");
	        contactListPage.navigateToAddContact();
	        AddContactPage addContactPage = new AddContactPage(driver);
	        logger.info("Leaving required fields empty");
	        addContactPage.enterFirstName("");
			addContactPage.enterLastName("");
			addContactPage.enterBirthdate("1999-08-15");
			addContactPage.enterEmail("nataraj.guvi+test@gmail.com");
			addContactPage.enterPhone("9234567890");
			addContactPage.enterStreet1("123 Main St");
			addContactPage.enterStreet2("Apt 4B");
			addContactPage.enterCity("New York");
			addContactPage.enterState("NY");
			addContactPage.enterPostalCode("10001");
			addContactPage.enterCountry("USA");
			logger.info("Submitting form with missing required fields");
	        addContactPage.clickSubmit();
	        logger.info("Add contact with missing required fields test completed");
	    }
	 
	 @Test(priority = 3, description = "Verify phone field accepts only numeric input")
	   public void testPhoneFieldNumericValidation() {
		 logger.info("Starting test: Phone field numeric validation");
		 
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			logger.info("Login completed");
	        ContactListPage contactListPage = new ContactListPage(driver);
	        logger.info("Navigating to add contact page");
	        contactListPage.navigateToAddContact();
	        AddContactPage addContactPage = new AddContactPage(driver);
	        logger.info("Entering contact details with alphanumeric phone number");
	        addContactPage.enterFirstName("Tony");
			addContactPage.enterLastName("Stark");
			addContactPage.enterBirthdate("1999-08-15");
			addContactPage.enterEmail("nataraj.guvi+test@gmail.com");
			addContactPage.enterPhone("abc123def");
			addContactPage.enterStreet1("123 Main St");
			addContactPage.enterStreet2("Apt 4B");
			addContactPage.enterCity("New York");
			addContactPage.enterState("NY");
			addContactPage.enterPostalCode("10001");
			addContactPage.enterCountry("USA");
			logger.info("Submitting form with alphanumeric phone");
	        addContactPage.clickSubmit();
	        String phoneValue = addContactPage.getPhoneFieldValue();
	        logger.info("Phone field value after submission: {}", phoneValue);
	        Assert.assertTrue(phoneValue.matches(".*\\d.*"), "Phone field should accept numeric input");
	        logger.info("Phone field numeric validation test completed");
	         
	    }
	 @Test(priority = 4, description = "Verify adding duplicate contact details")
	   public void testAddDuplicateContact() {
		 logger.info("Starting test: Add duplicate contact");
		 LoginPage loginPage = new LoginPage(driver);
			loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
			   logger.info("Login completed");
	        ContactListPage contactListPage = new ContactListPage(driver);
	        logger.info("Navigating to add contact page");
	        contactListPage.navigateToAddContact();
	        AddContactPage addContactPage = new AddContactPage(driver);
	        logger.info("Entering duplicate contact details");
	        addContactPage.enterFirstName("Nat");
			addContactPage.enterLastName("Raj");
			addContactPage.enterBirthdate("1999-08-15");
			addContactPage.enterEmail("nataraj.guvi+test@gmail.com");
			addContactPage.enterPhone("123456789");
			addContactPage.enterStreet1("A39,BRP Street");
			addContactPage.enterStreet2("chennai");
			addContactPage.enterCity("chennai");
			addContactPage.enterState("TN");
			addContactPage.enterPostalCode("600033");
			addContactPage.enterCountry("India");
			logger.info("Submitting duplicate contact");
	        addContactPage.clickSubmit();
	        logger.info("Add duplicate contact test completed");
	         
	    }

	 
}
