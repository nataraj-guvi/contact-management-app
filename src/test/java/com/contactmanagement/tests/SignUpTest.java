package com.contactmanagement.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.aventstack.extentreports.Status;
import com.contactmanagement.base.TestBase;
import com.contactmanagement.pages.ContactListPage;
import com.contactmanagement.pages.LoginPage;
import com.contactmanagement.pages.SignUpPage;
import com.contactmanagement.reports.ExtentManager;
import com.contactmanagement.testdata.ExcelDataProvider;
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

	@Test(priority = 1, dataProvider = "signupdata", dataProviderClass = TestDataProvider.class, description = "Signup contact with valid details - should succeed", enabled = true)
	public void testSignupWithValidDetails(String firstName, String lastName, String email, String password,
			String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) {
		test = ExtentManager.getTest().createNode("Signup contact with valid details - should succeed");
		try {
			 String generatedFirstName = firstName;
			    String generatedLastName = lastName;
			    String generatedEmail = email;
			    String generatedPassword = password;

			logger.info("Starting testSignUpWithValidInputs for user: {} {}", firstName, lastName);
			test.log(Status.INFO, "Starting testSignUpWithValidInputs for user: {} {}" + firstName + "" + lastName);
			logger.debug("Test data - Email: {}, Password length: {}", email, password.length());

			logger.info("Navigating to signup page");
			test.log(Status.INFO, "Navigating to signup page");
			LoginPage loginPage = new LoginPage(driver);
			loginPage.navigateToSignUp();
			logger.debug("Successfully navigated to signup page");
			logger.info("Filling signup form with provided data");
			test.log(Status.INFO, "Filling signup form with provided data");
			SignUpPage signUpPage = new SignUpPage(driver);

			try {
				signUpPage.signUp(firstName, lastName, email, password);
				logger.debug("Signup form submitted successfully");
				test.log(Status.INFO, "Signup form submitted successfully");
				System.out.println("Signup form submitted successfully");
			} catch (InterruptedException e) {
				logger.error("Signup process interrupted: {}", e.getMessage());
				test.log(Status.FAIL, "Signup process interrupted: {}" + e.getMessage());
				e.printStackTrace();
			}
			String currentUrl = driver.getCurrentUrl();

			logger.info("Current URL after signup: {}", currentUrl);
			test.log(Status.INFO, "Signup process interrupted: {}" + currentUrl);
			
			ContactListPage contactListPage = new ContactListPage(driver);
		
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			logger.info("Waiting for redirect to contact list");
			test.log(Status.INFO, "Waiting for redirect to contact list");
			wait.until(ExpectedConditions.urlContains("herokuapp"));
			logger.info("Initiating logout");
			test.log(Status.INFO, "Initiating logout");
			contactListPage.clickLogout();
			ExcelDataProvider edp=new ExcelDataProvider();
			edp.saveGeneratedDataToExcel(generatedFirstName, generatedLastName, generatedEmail, generatedPassword);
			logger.info("Signup and contact addition test completed successfully");
			test.log(Status.PASS, "Signup and contact addition test completed successfully");
		} catch (Exception e) {
			logger.error("Test failed with exception: {}", e.getMessage(), e);
			test.log(Status.FAIL, "Test failed with exception: " + e.getMessage());
			throw e;
		} finally {
			extent.flush();
		}
	}

	@Test(priority = 2, dataProvider = "AlreadyRegisteredEmail", dataProviderClass = TestDataProvider.class, description = "Signup with already registered email - should fail", enabled = true)
	public void testWithAlreadyRegisteredEmail(String firstName, String lastName, String email, String password,
			String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) {
		test = ExtentManager.getTest().createNode("Signup contact with already registered email details - should Fail");
		try {

			logger.info("Starting registration with already registered email data test");
			test.log(Status.INFO, "Starting registration with already registered email data test");

			LoginPage loginPage = new LoginPage(driver);
			loginPage.navigateToSignUp();
			logger.info("Navigated to signup page");
			test.log(Status.INFO, "Navigated to signup page");
			SignUpPage signUpPage = new SignUpPage(driver);
			try {
				logger.info("Attempting signup with invalid data");
				test.log(Status.INFO, "Attempting signup with already registered email data");
				signUpPage.signUp(firstName, lastName, email, password);
				logger.info("Signup form submitted with invalid data");
				test.log(Status.INFO, "Signup form submitted with already registered email data");
			} catch (InterruptedException e) {
				logger.error("Signup process interrupted: {}", e.getMessage());
				test.log(Status.FAIL, "Signup process interrupted: " + e.getMessage());
				e.printStackTrace();
			}

			String currentUrl = driver.getCurrentUrl();
			logger.info("Current URL after invalid signup attempt: {}", currentUrl);
			test.log(Status.INFO, "Current URL after invalid signup attempt: " + currentUrl);
			boolean shouldFail = currentUrl.contains("signup") || currentUrl.contains("error")
					|| !currentUrl.contains("contactList");
			Assert.assertTrue(shouldFail,
					"Registration with already registered email data should fail and not redirect to contact list");
			logger.info("Registration correctly failed - not redirected to contact list");
			test.log(Status.PASS, "Registration correctly failed - not redirected to contact list");
			try {
				WebElement errorElement = driver.findElement(By.cssSelector(".error, .alert-danger"));
				String errorMessage = errorElement.getText();
				logger.info("Error message displayed: {}", errorMessage);
				test.log(Status.INFO, "Error message displayed: " + errorMessage);
				System.out.println("Error message: " + errorElement.getText());
			} catch (Exception e) {
				logger.info("No error element found, which may be expected behavior");
				test.log(Status.INFO, "No error element found, which may be expected behavior");
			}
		} catch (Exception e) {
			logger.error("Invalid registration test failed with exception: {}", e.getMessage(), e);
			test.log(Status.FAIL, "Invalid registration test failed with exception: " + e.getMessage());
		} finally {
			extent.flush();
		}
	}

	@Test(priority = 3, dataProvider = "BlankFields", dataProviderClass = TestDataProvider.class, description = "Signup with empty email and password - should fail", enabled = true)
	public void testWithBlankFields(String firstName, String lastName, String email, String password, String birthdate,
			String phone, String street1, String street2, String city, String state, String postalCode,
			String country) {
		test = ExtentManager.getTest().createNode("Signup contact with empty email and password details - should Fail");
		try {
			String email1 = config.getProperty(email);
			String password1 = config.getProperty(password);
			logger.info("Starting registration with empty email and password test");
			test.log(Status.INFO, "Starting registration with empty email and password test");

			LoginPage loginPage = new LoginPage(driver);
			loginPage.navigateToSignUp();
			logger.info("Navigated to signup page");
			test.log(Status.INFO, "Navigated to signup page");
			SignUpPage signUpPage = new SignUpPage(driver);
			try {
				logger.info("Attempting signup with empty email and password data");
				test.log(Status.INFO, "Attempting signup with empty email and password data");
				signUpPage.signUp(firstName, lastName, email1, password1);
				logger.info("Signup form submitted with invalid data");
				test.log(Status.INFO, "Signup form submitted with empty email and password data");
			} catch (InterruptedException e) {
				logger.error("Signup process interrupted: {}", e.getMessage());
				test.log(Status.FAIL, "Signup process interrupted: " + e.getMessage());
				e.printStackTrace();
			}

			String currentUrl = driver.getCurrentUrl();
			logger.info("Current URL after with empty email and password signup attempt: {}", currentUrl);
			test.log(Status.INFO, "Current URL after with empty email and password signup attempt: " + currentUrl);
			boolean shouldFail = currentUrl.contains("signup") || currentUrl.contains("error")
					|| !currentUrl.contains("contactList");
			Assert.assertTrue(shouldFail,
					"Registration with empty email and password data should fail and not redirect to contact list");
			logger.info("Registration correctly failed - not redirected to contact list");
			test.log(Status.PASS, "Registration correctly failed - not redirected to contact list");
			try {
				WebElement errorElement = driver.findElement(By.cssSelector(".error, .alert-danger"));
				String errorMessage = errorElement.getText();
				logger.info("Error message displayed: {}", errorMessage);
				test.log(Status.INFO, "Error message displayed: " + errorMessage);
				System.out.println("Error message: " + errorElement.getText());
			} catch (Exception e) {
				logger.info("No error element found, which may be expected behavior");
				test.log(Status.INFO, "No error element found, which may be expected behavior");
			}
		} catch (Exception e) {
			logger.error("Invalid registration test failed with exception: {}", e.getMessage(), e);
			test.log(Status.FAIL, "Invalid registration test failed with exception: " + e.getMessage());
		} finally {
			extent.flush();
		}

	}

	@Test(priority = 4, dataProvider = "InvalidEmailFormat", dataProviderClass = TestDataProvider.class, description = "Signup with InvalidEmailFormat - should fail", enabled = true)
	public void testWithInvalidEmailFormat(String firstName, String lastName, String email, String password,
			String birthdate, String phone, String street1, String street2, String city, String state,
			String postalCode, String country) {
		test = ExtentManager.getTest().createNode("Signup contact with InvalidEmailFormat details - should Fail");
		try {
			String email1 = config.getProperty(email);
			logger.info("Starting registration with InvalidEmailFormat test");
			test.log(Status.INFO, "Starting registration with InvalidEmailFormat test");

			LoginPage loginPage = new LoginPage(driver);
			loginPage.navigateToSignUp();
			logger.info("Navigated to signup page");
			test.log(Status.INFO, "Navigated to signup page");
			SignUpPage signUpPage = new SignUpPage(driver);
			try {
				logger.info("Attempting signup with InvalidEmailFormat data");
				test.log(Status.INFO, "Attempting signup with InvalidEmailFormat data");
				signUpPage.signUp(firstName, lastName, email1, password);
				logger.info("Signup form submitted with InvalidEmailFormat data");
				test.log(Status.INFO, "Signup form submitted with InvalidEmailFormat data");
			} catch (InterruptedException e) {
				logger.error("Signup process interrupted: {}", e.getMessage());
				test.log(Status.FAIL, "Signup process interrupted: " + e.getMessage());
				e.printStackTrace();
			}

			String currentUrl = driver.getCurrentUrl();
			logger.info("Current URL after with InvalidEmailFormat signup attempt: {}", currentUrl);
			test.log(Status.INFO, "Current URL after with InvalidEmailFormat signup attempt: " + currentUrl);
			boolean shouldFail = currentUrl.contains("signup") || currentUrl.contains("error")
					|| !currentUrl.contains("contactList");
			Assert.assertTrue(shouldFail,
					"Registration with InvalidEmailFormat data should fail and not redirect to contact list");
			logger.info("Registration correctly failed - not redirected to contact list");
			test.log(Status.PASS, "Registration correctly failed - not redirected to contact list");
			try {
				WebElement errorElement = driver.findElement(By.cssSelector(".error, .alert-danger"));
				String errorMessage = errorElement.getText();
				logger.info("Error message displayed: {}", errorMessage);
				test.log(Status.INFO, "Error message displayed: " + errorMessage);
				System.out.println("Error message: " + errorElement.getText());
			} catch (Exception e) {
				logger.info("No error element found, which may be expected behavior");
				test.log(Status.INFO, "No error element found, which may be expected behavior");
			}
		} catch (Exception e) {
			logger.error("Invalid registration test failed with exception: {}", e.getMessage(), e);
			test.log(Status.FAIL, "Invalid registration test failed with exception: " + e.getMessage());
		} finally {
			extent.flush();
		}

	}

}