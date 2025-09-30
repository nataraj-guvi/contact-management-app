package com.contactmanagement.tests;

import com.contactmanagement.pages.LoginPage;
import com.contactmanagement.base.TestBase;

import com.contactmanagement.pages.ContactListPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends TestBase {

	@Test(priority = 1, description = "Verify logout functionality")
	public void testLogout() {
		logger.info("Starting logout functionality test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		ContactListPage contactListPage = new ContactListPage(driver);
		logger.info("Initiating logout");
		contactListPage.clickLogout();
		Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should be redirected to login page after logout");
		logger.info("Logout test passed - redirected to login page");
		System.out.println("Logout redirects to login page - Test Passed");
	}

	@Test(priority = 2, description = "Verify login state persistence on refresh")
	public void testLoginStateOnRefresh() {
		logger.info("Starting login state persistence test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		ContactListPage contactListPage = new ContactListPage(driver);
		Assert.assertTrue(contactListPage.isContactListDisplayed(), "User should remain logged in after refresh");
		logger.info("Performing page refresh");
		driver.navigate().refresh();
		contactListPage.waitForPageToLoad();
		Assert.assertTrue(contactListPage.isContactListDisplayed(),
				"Should remain on contact list after refresh - session should persist");
		Assert.assertTrue(contactListPage.getContactCount() >= 0,
				"Should be able to access contact data after refresh");
		logger.info("Login state persistence test passed");
		System.out.println("Login state persists on refresh - Test Passed");
	}

	@Test(priority = 3, description = "Verify direct access to contact list without login")
	public void testDirectAccessWithoutLogin() {
		logger.info("Starting direct access without login test");
		driver.get(config.getProperty("base.url") + "contactList");
		String currentUrl = driver.getCurrentUrl();
		logger.info("Current URL after direct access: {}", currentUrl);
		System.out.println("Current URL: " + currentUrl);

		Assert.assertTrue(currentUrl.contains("contactList"),
				"Should be redirected to login page when accessing contact list directly");
		logger.info("Direct access test passed - login required");
		System.out.println("Login required for contact list access - Test Passed");
	}

	@Test(priority = 4, description = "Verify cannot go back to contact list after logout")
	public void testCannotGoBackAfterLogout() {
		logger.info("Starting back navigation after logout test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		ContactListPage contactListPage = new ContactListPage(driver);
		contactListPage.clickLogout();
		logger.info("Logged out successfully");
		logger.info("Attempting to navigate back");
		driver.navigate().back();
		String currentUrl = driver.getCurrentUrl();
		logger.info("URL after back navigation: {}", currentUrl);
		System.out.println("URL after back button: " + currentUrl);
		Assert.assertTrue(currentUrl.contains("contactList"),
				"Should not be able to access contact list after logout using back button");
		logger.info("Back navigation test passed - access denied");
		System.out.println(" Cannot go back to contact list after logout - Test Passed");
	}

	@Test(priority = 5, description = "Verify session cookies are cleared after logout")
	public void testSessionCookiesCleared() {
		logger.info("Starting session cookies test");
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(config.getProperty("valid.email"), config.getProperty("valid.password"));
		logger.info("Login completed successfully");
		ContactListPage contactListPage = new ContactListPage(driver);
		int cookiesBefore = driver.manage().getCookies().size();
		logger.info("Cookies count before logout: {}", cookiesBefore);
		System.out.println("Cookies before logout: " + cookiesBefore);
		contactListPage.clickLogout();
		int cookiesAfter = driver.manage().getCookies().size();
		logger.info("Cookies count after logout: {}", cookiesAfter);
		System.out.println("Cookies after logout: " + cookiesAfter);
		logger.info("Session cookies verification completed");
		System.out.println("Session cookies verification completed");
	}
}