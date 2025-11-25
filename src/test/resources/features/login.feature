Feature: Sauce Labs Login

  Scenario: Login with valid credentials
    Given I open the browser
    When user enters 'standard_user' and 'secret_sauce'
    And click login button
    Then I should be logged in successfully