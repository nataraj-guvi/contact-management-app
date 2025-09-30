package com.contactmanagement.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class DeleteContactPage extends BasePage {
    
     @FindBy(id = "delete")
	    private WebElement deleteButton;
	 
    @FindBy(css = ".alert, .modal, [role='dialog']") 
    private WebElement confirmationDialog;
    
    @FindBy(xpath = "//button[contains(text(), 'OK') or contains(text(), 'Yes') or contains(text(), 'Delete')]")
    private WebElement confirmDeleteButton;
    
    @FindBy(xpath = "//button[contains(text(), 'Cancel') or contains(text(), 'No')]")
    private WebElement cancelDeleteButton;
    
    @FindBy(css = ".alert-message, .modal-body")
    private WebElement confirmationMessage;
    @FindBy(id = "return")
    private WebElement returnButton;

    public DeleteContactPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    public void clickReturn() {
        waitUtils.waitForElementClickable(returnButton);
        returnButton.click();
    }
   
    public boolean isConfirmationDialogDisplayed() {
        try {
            return confirmationDialog.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getConfirmationMessage() {
        try {
            return confirmationMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }
    
   
    public void confirmDelete() {
        waitForElementToBeClickable(confirmDeleteButton).click();
        logger.info("Confirmed contact deletion");
    }
    
   
    public void cancelDelete() {
        waitForElementToBeClickable(cancelDeleteButton).click();
        logger.info("Cancelled contact deletion");
    }
    
    
    public void waitForConfirmationDialog() {
        wait.until(ExpectedConditions.visibilityOf(confirmationDialog));
    }
}