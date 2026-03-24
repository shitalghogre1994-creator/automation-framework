package com.automation.tests.stepdefinitions;

import com.automation.tests.pageobjects.HomePage;
import com.automation.tests.pageobjects.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.junit.Assert.*;

public class LoginStepDefinitions {
    
    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    
    @Given("User is on Amazon homepage")
    public void userIsOnAmazonHomepage() {
        System.out.println("🚀 Starting browser in HEADED mode with Firefox...");
        
        // Use the downloaded geckodriver directly
        System.setProperty("webdriver.gecko.driver", "geckodriver.exe");
        
        System.out.println("🌐 Launching Firefox browser...");
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        
        System.out.println("📍 Navigating to Amazon homepage...");
        driver.get("https://www.amazon.in");
        
        homePage = new HomePage(driver);
        assertTrue("Amazon homepage should be displayed", homePage.isHomePageDisplayed());
        System.out.println("✅ Amazon homepage loaded successfully!");
    }
    
    @When("User navigates to login page")
    public void userNavigatesToLoginPage() {
        loginPage = homePage.navigateToLogin();
        assertTrue("Login page should be displayed", loginPage.isLoginPageDisplayed());
    }
    
    @And("User enters valid email {string}")
    public void userEntersValidEmail(String email) {
        loginPage.enterEmail(email);
    }
    
    @And("User enters valid password {string}")
    public void userEntersValidPassword(String password) {
        loginPage.enterPassword(password);
    }
    
    @And("User enters invalid email {string}")
    public void userEntersInvalidEmail(String email) {
        loginPage.enterEmail(email);
    }
    
    @And("User enters invalid password {string}")
    public void userEntersInvalidPassword(String password) {
        loginPage.enterPassword(password);
    }
    
    @And("User leaves email field empty")
    public void userLeavesEmailFieldEmpty() {
        loginPage.enterEmail("");
    }
    
    @And("User clicks continue button")
    public void userClicksContinueButton() {
        loginPage.clickContinue();
    }
    
    @And("User clicks on sign in button")
    public void userClicksOnSignInButton() {
        loginPage.clickSignIn();
    }
    
    @Then("User should be logged in successfully")
    public void userShouldBeLoggedInSuccessfully() {
        // Wait for potential login to complete
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        homePage = new HomePage(driver);
        String username = homePage.getLoggedInUserName();
        assertNotNull("User should be logged in", username);
    }
    
    @Then("User should see their username on the homepage")
    public void userShouldSeeTheirUsernameOnTheHomepage() {
        String username = homePage.getLoggedInUserName();
        assertNotNull("Username should be displayed", username);
        System.out.println("Logged in user: " + username);
    }
    
    @Then("User should see an error message")
    public void userShouldSeeAnErrorMessage() {
        String errorMessage = loginPage.getErrorMessage();
        assertNotNull("Error message should be displayed", errorMessage);
        System.out.println("Error message: " + errorMessage);
    }
    
    @Then("User should remain on login page")
    public void userShouldRemainOnLoginPage() {
        assertTrue("User should remain on login page", loginPage.isLoginPageDisplayed());
    }
    
    @Then("User should see an error message for empty email")
    public void userShouldSeeAnErrorMessageForEmptyEmail() {
        String errorMessage = loginPage.getErrorMessage();
        assertNotNull("Error message for empty email should be displayed", errorMessage);
        System.out.println("Empty email error: " + errorMessage);
    }
    
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
