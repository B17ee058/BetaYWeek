Feature: Home page validation in amazon
  @Regression1
  Scenario: Search function of Amazon
    Given user navigate to amazon homepage
    When user enter product name "iphone" in search box
    And user click on search icon
    Then user validate the search result
    And user validate the title