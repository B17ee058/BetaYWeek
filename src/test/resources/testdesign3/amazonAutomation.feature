Feature: validating function
  @AmazonTest1
  Scenario: Validation if Baby wish list navigation
    Given user navigate to amazon homepage
    When user clicks on baby wishlist
    Then validate the baby wishlist Text
@AmazonTest2
    Scenario:  DropDown handling
      Given user navigate to amazon homepage
      When  user select some specific dropdown value
      And  user extract all the dropdown value
      Then verify the dropdown value