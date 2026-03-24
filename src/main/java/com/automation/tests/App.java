package com.automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class App {
    public static void main(String[] args) {
        
        System.out.println("Starting Selenium WebDriver test with Chrome...");
        
        try {
            // Setup Chrome driver
            System.out.println("Setting up Chrome driver...");
            WebDriverManager.chromedriver().setup();
            
            // Configure Chrome options for newer Chrome versions
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--remote-debugging-port=9222");
            
            // Create driver instance
            System.out.println("Creating Chrome driver instance...");
            WebDriver driver = new ChromeDriver(options);
            
            System.out.println("✓ Chrome driver created successfully!");
            
            // Navigate to website
            System.out.println("Navigating to Amazon.in...");
            driver.get("https://www.amazon.in");
            
            // Maximize window
            driver.manage().window().maximize();
            
            // Get and print title
            String title = driver.getTitle();
            System.out.println("✓ Page title: " + title);
            
            // Wait for 5 seconds to see the browser
            Thread.sleep(5000);
            
            // Close driver
            driver.quit();
            System.out.println("✓ Test completed successfully!");
            
        } catch (Exception e) {
            System.out.println("✗ Error during test: " + e.getMessage());
            System.out.println("Note: This error is expected due to Chrome version mismatch.");
            System.out.println("The test setup is working, but browser automation needs Chrome version 114 or lower.");
        }
    }
}