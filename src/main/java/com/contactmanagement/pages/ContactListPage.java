	package com.contactmanagement.pages;
	import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	
	import java.time.Duration;
	import java.util.List;

	public class ContactListPage extends BasePage {
	    @FindBy(id = "add-contact")
	    private WebElement addContactButton;
	    
	    @FindBy(id = "return")
	    private WebElement returnButton;
	   
	    @FindBy(className = "contactTable")
	    private WebElement contactTable;
	    
	    @FindBy(css = "tr.contactTableBodyRow")
	    private List<WebElement> contactRows;
	    
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(2)")
	    private List<WebElement> nameCells;
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(3)") 
	    private List<WebElement> birthdateCells;
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(4)")
	    private List<WebElement> emailCells;
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(5)") 
	    private List<WebElement> phoneCells;
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(6)") 
	    private List<WebElement> addressCells;
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(7)") 
	    private List<WebElement> cityStateCells;
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(8)") 
	    private List<WebElement> countryCells;
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(2) a")
	    private List<WebElement> nameLinks;
	    
	    @FindBy(css = "tr.contactTableBodyRow td:nth-child(2)") 
	    private List<WebElement> nameCellsForClick;
	    @FindBy(id = "edit-contact")
	    private WebElement editButtons;
	    @FindBy(css = ".contact-item")
	    private List<WebElement> contactItems;
	    
	    @FindBy(css = ".contact-email")
	    private List<WebElement> contactEmails;
	    
	    @FindBy(css = ".contact-phone")
	    private List<WebElement> contactPhones;
	   
	   
	   
	    @FindBy(css = ".contactTable td:first-child")
	    private List<WebElement> contactNames;
	    
	    @FindBy(id = "search")
	    private WebElement searchField;
	    
	    @FindBy(id = "search-button")
	    private WebElement searchButton;
	    
	    @FindBy(className = "contact-details")
	    private WebElement contactDetails;
	    
	    @FindBy(css = ".alert-success")
	    private WebElement successMessage;
	    
	    @FindBy(id = "delete")
	    private WebElement deleteButtons; 
	    
	    
	    @FindBy(id = "logout")
	    private WebElement logoutButton;
	    

	    public ContactListPage(WebDriver driver) {
	        super(driver);
	        PageFactory.initElements(driver, this);
	    }

	    
	    public void navigateToAddContact() {
	        waitForElement(addContactButton).click();
	        logger.info("Navigated to Add Contact page");
	    }

	    public void clickReturn() {
			waitUtils.waitForElementClickable(returnButton);
			returnButton.click();
		}
	    public void clickLogout() {
	        waitForElement(logoutButton).click();
	        logger.info("Clicked logout button");
	    }

	    
	    public void clickAddContact() {
	        waitUtils.waitForElementClickable(addContactButton);
	        addContactButton.click();
	    }
	    
	   
	    public boolean isContactListDisplayed() {
	        try {
	            return waitForElement(contactTable).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public boolean isContactPresent(String contactName) {
	        for (WebElement nameElement : contactNames) {
	            if (nameElement.getText().contains(contactName)) {
	                return true;
	            }
	        }
	        return false;
	    }
	    public void clickFirstContact() {
	        if (!nameCells.isEmpty()) {
	            nameCells.get(0).click();
	            logger.info("Clicked on first contact");
	            waitForElementToBeClickable(editButtons).click();
	        }
	    }
	    
	  
	    public void deleteFirstContact() {
	        if (!nameCells.isEmpty()) {
	        	nameCells.get(0).click();
	            logger.info("Deleted first contact in the list");
	            waitForElementToBeClickable(deleteButtons).click();
	        }
	    }

	    public String getFirstContactEmail() {
	        if (!emailCells.isEmpty()) {
	            return emailCells.get(0).getText();
	        }
	        return "";
	    }
	    public String getFirstContactPhone() {
	        if (!phoneCells.isEmpty()) {
	            return phoneCells.get(0).getText();
	        }
	        return "";
	    }
	    public String getFirstContactName() {
	        if (!contactNames.isEmpty()) {
	            return contactNames.get(0).getText();
	        }
	        return "";
	    }

	    public void viewFirstContactDetails() {
	        if (!contactNames.isEmpty()) {
	            contactNames.get(0).click();
	            logger.info("Viewed first contact details");
	        }
	    }

	    public boolean isContactDetailsDisplayed() {
	        try {
	            return waitForElement(contactDetails).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public String getSuccessMessage() {
	        try {
	            return waitForElement(successMessage).getText();
	        } catch (Exception e) {
	            return "";
	        }
	    }
	    
	    public void selectContactByName(String contactName) {
	        for (int i = 0; i < nameCells.size(); i++) {
	            if (nameCells.get(i).getText().trim().equalsIgnoreCase(contactName)) {
	              
	                nameCells.get(i).click();
	                logger.info("Selected contact: " + contactName);
	                return;
	            }
	        }
	        logger.warn("Contact not found: " + contactName);
	    }
	    

	    public String getContactNameByIndex(int index) {
	        if (index >= 0 && index < nameCells.size()) {
	            return nameCells.get(index).getText().trim();
	        }
	        return "";
	    }
	    
	    public String getContactEmailByName(String contactName) {
	        for (int i = 0; i < contactNames.size(); i++) {
	            if (contactNames.get(i).getText().contains(contactName)) {
	                return contactEmails.get(i).getText();
	            }
	        }
	        return "";
	    }
	    public String getContactPhoneByName(String contactName) {
	        for (int i = 0; i < contactNames.size(); i++) {
	            if (contactNames.get(i).getText().contains(contactName)) {
	                return contactPhones.get(i).getText();
	            }
	        }
	        return "";
	    }

	    public String getContactEmailByIndex(int index) {
	        if (index >= 0 && index < emailCells.size()) {
	            return emailCells.get(index).getText().trim();
	        }
	        return "";
	    }
	    
	    public String getContactPhoneByIndex(int index) {
	        if (index >= 0 && index < phoneCells.size()) {
	            return phoneCells.get(index).getText().trim();
	        }
	        return "";
	    }

	    public String getContactBirthdateByIndex(int index) {
	        if (index >= 0 && index < birthdateCells.size()) {
	            return birthdateCells.get(index).getText().trim();
	        }
	        return "";
	    }
	    public String getContactAddressByIndex(int index) {
	        if (index >= 0 && index < addressCells.size()) {
	            return addressCells.get(index).getText().trim();
	        }
	        return "";
	    }

	    public String getContactCityStateByIndex(int index) {
	        if (index >= 0 && index < cityStateCells.size()) {
	            return cityStateCells.get(index).getText().trim();
	        }
	        return "";
	    }
	    public String getContactCountryByIndex(int index) {
	        if (index >= 0 && index < countryCells.size()) {
	            return countryCells.get(index).getText().trim();
	        }
	        return "";
	    }

	    
	    public int getContactIndexByEmail(String email) {
	        for (int i = 0; i < emailCells.size(); i++) {
	            if (emailCells.get(i).getText().trim().equalsIgnoreCase(email)) {
	                return i;
	            }
	        }
	        return -1;
	    }
	    public int getContactIndexByName(String contactName) {
	        for (int i = 0; i < nameCells.size(); i++) {
	            if (nameCells.get(i).getText().trim().equalsIgnoreCase(contactName)) {
	                return i;
	            }
	        }
	        return -1;
	    }
	   
	   
	    public int getRandomContactIndex() {
	        if (contactRows.size() > 0) {
	            return (int) (Math.random() * contactRows.size());
	        }
	        return -1;
	    }
	    
	    public List<String> getAllContactNames() {
	        return nameCells.stream()
	                .map(WebElement::getText)
	                .map(String::trim)
	                .toList();
	    }

	    
	    public void waitForPageToLoad() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("contactTable")));
	    }

	    public int getContactCount() {
	        return contactRows.size();
   }
	        
	    public void printAllContacts() {
	        System.out.println("=== CONTACT LIST ===");
	        for (int i = 0; i < getContactCount(); i++) {
	            System.out.println("Contact " + i + ":");
	            System.out.println("  Name: " + getContactNameByIndex(i));
	            System.out.println("  Email: " + getContactEmailByIndex(i));
	            System.out.println("  Phone: " + getContactPhoneByIndex(i));
	            System.out.println("  Birthdate: " + getContactBirthdateByIndex(i));
	            System.out.println("  Address: " + getContactAddressByIndex(i));
	            System.out.println("  City/State: " + getContactCityStateByIndex(i));
	            System.out.println("  Country: " + getContactCountryByIndex(i));
	            System.out.println("-----------");
	        }
	    }

	}
	