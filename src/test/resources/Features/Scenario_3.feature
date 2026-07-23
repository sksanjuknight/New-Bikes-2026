Feature: Data Driven Invalid Login
  Scenario Outline: Login with invalid emails
    Given User is on ZigWheels homepage
    When User tries invalid Google login with "<email>"
    Then Error message should be captured

    Examples:
      | email     |
      | testuser@ |
      | abcxyz@   |
