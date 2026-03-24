Feature: Amazon Login Demo

  Scenario: Demo login test in headed mode
    Given User is on Amazon homepage
    When User navigates to login page
    Then User should see login page displayed
