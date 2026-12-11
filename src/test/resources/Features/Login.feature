Feature: Login Functionality


Scenario: Verify login with valid credentials
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    Then user should be logged in successfully





