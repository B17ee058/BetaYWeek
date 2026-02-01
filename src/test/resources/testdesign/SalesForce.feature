Feature: Login Validation for Salesforce Application

@Test1 @Regression
  Scenario: Validation of login function with valid data
    Given user navigates to salesforce login page
    When user enter the username "xyz@gmail.com" and password "abc"
    And user clicks on login button
    Then user should navigate to the homepage application

@Test2 @Smoke
    Scenario: validation of login function with invalid data
      Given user navigates to salesforce login page
      When user enter the username "abc@gmail.com" and password "ab9c"
      And user clicks on login button
      Then user validate the error message
@Test3 @Smoke
      Scenario Outline: Validation of login function with multiple login data
        Given user navigates to salesforce login page
        When user enter the username "<Username>" and password "<Password>"
        And user clicks on login button
        Then user validate the error message
        Examples:
        | Username | Password |
        |happy     |iop       |
        |sad       |opp       |