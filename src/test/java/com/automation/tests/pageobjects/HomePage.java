package com.automation.tests.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    
    @FindBy(id = "nav-link-accountList")
    private WebElement accountListLink;
    
    @FindBy(css = ".nav-line-1")
    private WebElement userName;
    
    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;
    
    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;
    
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    public boolean isHomePageDisplayed() {
        try {
            // Wait for page to load and check multiple elements
            Thread.sleep(2000);
            
            // Try search box first
            if (searchBox.isDisplayed()) {
                return true;
            }
            
            // Try account list as fallback
            if (accountListLink.isDisplayed()) {
                return true;
            }
            
            // Check if we're on Amazon by title
            String title = driver.getTitle();
            return title != null && title.toLowerCase().contains("amazon");
            
        } catch (Exception e) {
            System.out.println("⚠️ HomePage check error: " + e.getMessage());
            return false;
        }
    }
    
    public String getLoggedInUserName() {
        try {
            return userName.getText();
        } catch (Exception e) {
            return null;
        }
    }
    
    public void searchForProduct(String product) {
        searchBox.clear();
        searchBox.sendKeys(product);
        searchButton.click();
    }
    
    public LoginPage navigateToLogin() {
        accountListLink.click();
        return new LoginPage(driver);
    }
}
