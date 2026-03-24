package com.automation.tests.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    
    @FindBy(id = "nav-link-accountList")
    private WebElement accountListLink;
    
    @FindBy(id = "ap_email")
    private WebElement emailInput;
    
    @FindBy(id = "continue")
    private WebElement continueButton;
    
    @FindBy(id = "ap_password")
    private WebElement passwordInput;
    
    @FindBy(id = "signInSubmit")
    private WebElement signInButton;
    
    @FindBy(css = ".a-alert-error")
    private WebElement errorMessage;
    
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    public void navigateToLoginPage() {
        accountListLink.click();
        wait.until(ExpectedConditions.visibilityOf(emailInput));
    }
    
    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }
    
    public void clickContinue() {
        continueButton.click();
    }
    
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }
    
    public void clickSignIn() {
        signInButton.click();
    }
    
    public void login(String email, String password) {
        navigateToLoginPage();
        enterEmail(email);
        clickContinue();
        enterPassword(password);
        clickSignIn();
    }
    
    public String getErrorMessage() {
        try {
            return errorMessage.getText();
        } catch (Exception e) {
            return null;
        }
    }
    
    public boolean isLoginPageDisplayed() {
        try {
            return emailInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
