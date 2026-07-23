Feature: Upcoming Honda Bikes
  As a user
  I want to view upcoming Honda bikes
  So that I can check models under 4Lac

  Scenario: Display Honda upcoming bikes under 4Lac
    Given User is on ZigWheels homepage
    When User navigates to Upcoming Honda Bikes
    Then Display Honda bikes under 4Lac
