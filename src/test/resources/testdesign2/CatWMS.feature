Feature: Customer Creation CAT

  Scenario Outline: Customer Function of CAT
    Given user navigates to the CAT Login page
    When user enter username
    When user enter password
    And user click login
    Then user validate login
    Examples:
     Username | Password |

