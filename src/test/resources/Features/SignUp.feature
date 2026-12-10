Feature: Signup Functionality


  Scenario: Verify user able to see "New User Signup!" on signup page
    Given user is on signup page
    Then  user able to see "New User Signup!" on signup page


  Scenario: Verify user able to signup successfully
    Given user is on signup page
    When user enters valid name "Tester"
    And user enters valid email "Tester04@yopmail.com"
    And user clicks on signup button
    Then user should be signup in successfully


  Scenario: Verify user able to enter account information successfully
    Given user is on signup page
    When user enters valid name "Tester"
    And user enters valid email "Tester09@yopmail.com"
    And user clicks on signup button
    Then user should be signup in successfully
    And user should see "ENTER ACCOUNT INFORMATION" text
    When user selects marital status
    And name field should be pre-filled with "Tester" name
    And email field should be pre-filled with "Tester09@yopmail.com" email
    And user enters strong password "Test@123"
    When user select day 10, month 5 and year 2000
    And user selects the newsletter checkbox
    And user selects the special offers checkbox

    Scenario: Verify user able to enter address details successfully
      Given user is on signup page
      When user enters valid name "Tester"
      And user enters valid email "Tester08@yopmail.com"
      And user clicks on signup button
      Then user should be signup in successfully
      And user should see "ADDRESS INFORMATION"
      When user enter firstname "Tester"
      And user enter lastname "Test"
      And user enter company name "EY Technology"
      Then user fill address "Street 12, EY Technology, Haryana"
      And user select country name "India"
      And user enter state name "Haryana"
      And user enter city name "Chandigarh"
      And user enter zipcode "132112"
      And user enter mobile number "9988664322"
      Then user clicks on create account button


Scenario: User able to create his/her account successfully
  Given user is on signup page
  When user enters valid name "Tester"
  And user enters valid email "Tester15@yopmail.com"
  And user clicks on signup button
  When user selects marital status
  And name field should be pre-filled with "Tester" name
  And email field should be pre-filled with "Tester15@yopmail.com" email
  And user enters strong password "Test@123"
  When user select day 10, month 5 and year 2000
  And user selects the newsletter checkbox
  And user selects the special offers checkbox
  When user enter firstname "Tester"
  And user enter lastname "Test"
  And user enter company name "EY Technology"
  Then user fill address "Street 12, EY Technology, Haryana"
  And user select country name "India"
  And user enter state name "Haryana"
  And user enter city name "Chandigarh"
  And user enter zipcode "132112"
  And user enter mobile number "9988664322"
  Then user clicks on create account button
