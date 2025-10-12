package com.contactmanagement.tests;

import java.time.Duration;
import java.util.concurrent.TimeoutException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.contactmanagement.pages.LoginPage;
import com.contactmanagement.reports.ExtentManager;
import com.aventstack.extentreports.Status;
import com.contactmanagement.base.TestBase;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.testdata.TestDataProvider;

public class LoginTest extends TestBase {

	@Test(priority = 1, dataProvider = "validLoginData", dataProviderClass = TestDataProvider.class, description = "Verify login with valid credentials", enabled = true)
	public void testValidLogin(String emailKey, String passwordKey, String expectedSuccessStr) {

		boolean expectedSuccess = "TRUE".equalsIgnoreCase(expectedSuccessStr);

		test = ExtentManager.getTest().createNode("Valid Login Test");

		try {
			logger.info("Starting valid login test with data provider keys: {}, {}", emailKey, passwordKey);
			test.log(Status.INFO, "Starting valid login test with data provider keys");
			String email = config.getProperty(emailKey);
			String password = config.getProperty(passwordKey);
			System.out.println("Testing with - Email: " + email + ", Password: " + password + ", Expected Success: "
					+ expectedSuccess);
			logger.info("Testing with - Email: {}, Password: {}, Expected Success: {}", email, password,
					expectedSuccess);
			test.log(Status.INFO, "Testing with - Email: {}," + email + " Password: {}," + password
					+ " Expected Success: {}" + expectedSuccess);
			LoginPage loginPage = new LoginPage(driver);
			logger.info("Attempting login");
			test.log(Status.INFO, "Attempting login");
			loginPage.login(email, password);
			if (expectedSuccess) {
				logger.info("Should be redirected to contact list after successful login");
				test.log(Status.INFO, "Should be redirected to contact list after successful login");
				ContactListPage contactListPage = new ContactListPage(driver);
				Assert.assertTrue(contactListPage.isContactListDisplayed(),
						"Should be redirected to contact list after successful login");
				logger.info("Valid login test passed");
				test.log(Status.PASS, "Valid login test passed");
				contactListPage.clickLogout();
			} else {
				logger.info("Verifying login failure handling");
				test.log(Status.FAIL, "Verifying login failure handling");
				Assert.assertTrue(loginPage.isLoginPageDisplayed(),
						"Should remain on login page or show error for invalid credentials");
				logger.info("Invalid credentials handled correctly");
				test.log(Status.INFO, "Invalid credentials handled correctly");

			}
		}

		catch (Exception e) {
			logger.error("Test failed with error: {}", e.getMessage());
			Assert.fail("Test failed with error: " + e.getMessage());
			test.log(Status.FAIL, "Test failed with error: {} " + e.getMessage());
		} finally {
			extent.flush();
		}
	}

	@Test(priority = 2, dataProvider = "incorrectPasswordData", dataProviderClass = TestDataProvider.class, description = "Verify login with incorrect password", enabled = true)
	
public void testInvalidPassword(String emailKey, String passwordKey, String expectedSuccessStr)
			throws TimeoutException {

		boolean expectedSuccess = "FALSE".equalsIgnoreCase(expectedSuccessStr);
		test = ExtentManager.getTest().createNode("Incorrect Password Data Login Test");

		try {
			logger.info("Starting incorrect password test");
			test.log(Status.INFO, "Starting incorrect password test");
			String email = config.getProperty(emailKey);
			String password = config.getProperty(passwordKey);
			logger.info("Attempting login with incorrect password");
			test.log(Status.INFO, "Attempting login with incorrect password");
			System.out.println("Testing with - Email: " + email + ", Password: " + password + ", Expected Success: "
					+ expectedSuccess);
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(email, password);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			logger.info("Waiting for error message to appear");
			test.log(Status.INFO, "Waiting for error message to appear");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));
			WebElement warning = driver.findElement(By.id("error"));
			String warningMessage = warning.getText();
			logger.info("Displayed error message: {}", warningMessage);
			test.log(Status.INFO, "Displayed Error message" + warningMessage);
			System.out.println("Diplayed message: " + warningMessage);
			Assert.assertTrue(warningMessage.contains("Incorrect username or password"),
					"Should show proper error message. Got: " + warningMessage);
			logger.info("Incorrect password test passed");
			test.log(Status.PASS, "Incorrect password test passed");
		} catch (Exception e) {
			logger.error("Unexpected error in incorrect password test: {}", e.getMessage());
			test.log(Status.WARNING, "Unexpected error in incorrect password test:" + e.getMessage());
			Assert.fail("Unexpected error: " + e.getMessage());
		} finally {
			extent.flush();
		}
	}
	
	@Test(priority = 3, dataProvider = "EmptyFields", dataProviderClass = TestDataProvider.class, description = "Verify login with empty fields", enabled = true)
	
public void testEmptyFields(String emailKey, String passwordKey, String expectedSuccessStr)
			throws TimeoutException {
		boolean expectedSuccess = "FALSE".equalsIgnoreCase(expectedSuccessStr);
		test = ExtentManager.getTest().createNode("Login with empty fields");
		try {
			logger.info("Starting empty fields login test");
			String email = config.getProperty(emailKey);
			String password = config.getProperty(passwordKey);
			test.log(Status.INFO, "Starting empty fields login test");
			System.out.println("Testing with - Email: " + email + ", Password: " + password + ", Expected Success: "
					+ expectedSuccess);
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(email, password);

			logger.info("Clicking login without entering data");
			test.log(Status.INFO, "Clicking login without entering data");
			loginPage.clickLoginWithoutEnteringData();
			boolean validationAppeared = loginPage.waitForValidationMessages(5);
			String emailValidation = loginPage.getEmailValidationMessage();
			String passwordValidation = loginPage.getPasswordValidationMessage();
			logger.info("Email validation message: {}", emailValidation);
			logger.info("Password validation message: {}", passwordValidation);
			test.log(Status.INFO, "Email validation message" + emailValidation);
			test.log(Status.INFO, "Password validation message" + passwordValidation);
			System.out.println("Email validation: " + emailValidation);
			System.out.println("Password validation: " + passwordValidation);
			Assert.assertTrue(validationAppeared, "Validation messages should be shown for empty fields. "
					+ "Email msg: " + emailValidation + ", Password msg: " + passwordValidation);
			Assert.assertTrue(loginPage.isLoginPageDisplayed(),
					"Should remain on login page after empty form submission");
			logger.info("Empty fields login test passed");
			test.log(Status.PASS, "Empty fields login test passed");
		} catch (Exception e) {
			logger.error("Empty fields login test failed with error: {}", e.getMessage(), e);
			test.log(Status.FAIL, "Empty fields login test failed: " + e.getMessage());
			throw e;

		} finally {
			extent.flush();
		}
	}

	
	@Test(priority = 4, dataProvider = "incorrectEmailData", dataProviderClass = TestDataProvider.class, description = "Verify login with invalid email format", enabled = true)
	public void testInvalidEmailFormat(String emailKey, String passwordKey, String expectedSuccessStr)
			throws TimeoutException {
		boolean expectedSuccess = "FALSE".equalsIgnoreCase(expectedSuccessStr);
		//
		test = ExtentManager.getTest().createNode("Login with Incorrect EmailData fields");
		try {
			logger.info("Starting invalid email format test");
			String email = config.getProperty(emailKey);
			String password = config.getProperty(passwordKey);
			System.out.println("Testing with - Email: " + email + ", Password: " + password + ", Expected Success: "
					+ expectedSuccess);
			logger.info("Testing with invalid email format: {}", email);
			test.log(Status.INFO, "Testing with invalid email format" + email);
			System.out.println("Testing with - Invalid Email: " + email + ", Password: " + password);
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(email, password);
			boolean isEmailValid = loginPage.isEmailFormatValid();
			String validationMessage = loginPage.getEmailValidationMessage();
			logger.info("Email validation message: {}", validationMessage);
			logger.info("Is email format valid: {}", isEmailValid);
			test.log(Status.INFO, "Email validation message" + validationMessage);
			test.log(Status.INFO, "Is email format valid" + isEmailValid);
			System.out.println("Email validation message: " + validationMessage);
			System.out.println("Is email format valid: " + isEmailValid);
			boolean hasEmailError = !validationMessage.toLowerCase().contains("no validation") || !isEmailValid;
			Assert.assertTrue(hasEmailError, "Validation error should be shown for invalid email format. " + "Message: "
					+ validationMessage + ", Is valid: " + isEmailValid);
			Assert.assertTrue(loginPage.isLoginPageDisplayed(),
					"Should remain on login page after invalid email submission");
			logger.info("Invalid email format test passed");
			test.log(Status.PASS, "Invalid email format test passed");

		} catch (Exception e) {
			logger.error("Invalid email format test failed with error: {}", e.getMessage());
			test.log(Status.FAIL, "Invalid email format test failed with error" + e.getMessage());
			Assert.fail("Test failed with error: " + e.getMessage());
		} finally {
			extent.flush();
		}
	}

	
	@Test(priority = 5, dataProvider = "passwordFieldData", dataProviderClass = TestDataProvider.class, description = "Verify password field masks input", enabled = true)
	public void testPasswordFieldMasksInput(String emailKey, String passwordKey, String expectedSuccessStr)
			throws TimeoutException {
		boolean expectedSuccess = "TRUE".equalsIgnoreCase(expectedSuccessStr);

		test = ExtentManager.getTest().createNode("Verify password field masks input");
		try {
			logger.info("Starting password field masking test");
			test.log(Status.INFO, "Starting password field masking test");
			String email = config.getProperty(emailKey);
			String password = config.getProperty(passwordKey);
			System.out.println("Testing with - Email: " + email + ", Password: " + password + ", Expected Success: "
					+ expectedSuccess);
			LoginPage loginPage = new LoginPage(driver);
			loginPage.login(email, password);
			WebElement passwordField = loginPage.getPasswordInput();
			String fieldType = passwordField.getAttribute("type");
			logger.info("Password field type: {}", fieldType);
			test.log(Status.INFO, "Password field type" + fieldType);
			System.out.println("Password field type: " + fieldType);
			Assert.assertEquals(fieldType, "password", "Password field must have type='password' to mask input");
			String storedValue = passwordField.getAttribute("value");
			logger.info("Stored value in password field: {}", storedValue);
			test.log(Status.INFO, "Stored value in password field" + storedValue);
			System.out.println("Stored value (should be actual password): " + storedValue);
			Assert.assertEquals(storedValue, password, "Password field should store the actual value correctly");
			String textContent = passwordField.getText();
			logger.info("Text content of password field: {}", textContent);
			test.log(Status.INFO, "Text content of password field" + textContent);
			System.out.println("Text content (should be empty/bullets): " + textContent);
			if (!textContent.isEmpty()) {
				Assert.assertNotEquals(textContent, password, "Password field should not display plain text");
			}
			logger.info("Password field masking test passed");
			test.log(Status.PASS, "Password field masking test passed");
			System.out.println(" Password field properly masks input while storing value correctly");

		} catch (Exception e) {
			logger.error("Password field masking test failed with error: {}", e.getMessage());
			test.log(Status.FAIL, "Password field masking test failed with error" + e.getMessage());
			Assert.fail("Test failed with error: " + e.getMessage());
		} finally {
			extent.flush();
		}
	}

}
