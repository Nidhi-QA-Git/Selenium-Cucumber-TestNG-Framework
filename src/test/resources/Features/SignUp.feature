Feature: Signup Functionality


  Scenario: Verify user able to see "New User Signup!" on signup page
    Given user is on signup page
    Then  user able to see "New User Signup!git status" on signup page


  Scenario: Verify user able to signup successfully
    Given user is on signup page
    When user enters valid name "Tester"
    And user enters valid email "Tester04@yopmail.com"
    And user clicks on signup button
    Then user should be signup in successfully


  Scenario: Verify user able to enter account information successfully
    Given user is on signup page
    When user enters valid name "Tester"
    And user enters valid email "Tester06@yopmail.com"
    And user clicks on signup button
    Then user should be signup in successfully
    And user should see "ENTER ACCOUNT INFORMATION" text
    When user selects marital status
    And name field should be pre-filled
    And email field should be pre-filled
    When user select day 10, month 5 and year 2000
    And user selects the newsletter checkbox
    And user selects the special offers checkbox



