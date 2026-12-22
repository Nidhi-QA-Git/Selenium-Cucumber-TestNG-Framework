Feature: Home page Functionality

  Scenario: Verify user able to navigate on home page successfully
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page


  Scenario: Verify website logo is displayed
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    And user able to see website logo

  Scenario: Verify user able to see all navigation menu links
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to see all navigation menu link

  Scenario: Verify Products navigation link is working
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to clicks products navigation menu link

  Scenario: Verify Cart navigation link is working
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to clicks cart navigation menu link

  Scenario: Verify contact us navigation link is working
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to clicks contact us navigation menu link

  Scenario: Verify logout navigation link is working
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to clicks logout navigation menu link

  Scenario: Verify delete account navigation link is working
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to clicks delete account navigation menu link

  Scenario: Verify test cases navigation link is working
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to clicks test cases navigation menu link

  Scenario: Verify api testing navigation link is working
    Given user is on login page
    When user enters valid email "Tester14@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to clicks api testing navigation menu link

  Scenario: Verify video tutorials navigation link is working
    Given user is on login page
    When user enters valid email "Tester15@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user able to clicks video tutorials navigation menu link

Scenario: User able to add to cart product through women category
  Given user is on login page
  When user enters valid email "Tester15@yopmail.com" and password "Test@123"
  And user clicks on login button
  And user navigate on home page
  Then user clicks on women option under category section
  And user clicks on tops field
  Then user clicks on view product option


  Scenario: User able to see view cart product details
    Given user is on login page
    When user enters valid email "Tester15@yopmail.com" and password "Test@123"
    And user clicks on login button
    And user navigate on home page
    Then user clicks on women option under category section
    And user clicks on tops field
    And user add to cart the products
    And user clicks on view cart link
    And user navigate on view cart page