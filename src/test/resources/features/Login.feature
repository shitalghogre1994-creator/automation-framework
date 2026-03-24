Feature: Amazon Login Functionality

  Scenario: Successful login with valid credentials
    Given User is on Amazon homepage
    When User navigates to login page
    And User enters valid email "test@example.com"
    And User enters valid password "password123"
    And User clicks on sign in button
    Then User should be logged in successfully
    And User should see their username on the homepage

  Scenario: Unsuccessful login with invalid credentials
    Given User is on Amazon homepage
    When User navigates to login page
    And User enters invalid email "invalid@example.com"
    And User enters invalid password "wrongpassword"
    And User clicks on sign in button
    Then User should see an error message
    And User should remain on login page

  Scenario: Login with empty email field
    Given User is on Amazon homepage
    When User navigates to login page
    And User leaves email field empty
    And User clicks continue button
    Then User should see an error message for empty email
