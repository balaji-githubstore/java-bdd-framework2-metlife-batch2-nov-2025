Feature: Login
  In order to use the crm application
  as a salesforce user
  I want to login to the system

  Scenario: Invalid Login
    Given User get into the salesforce application
    When User click on login for launch page
    And User selects the salesforce product for login
    And User provides username as "saul"
    And User provides password as "admin123"
    And User click on login
    Then User should get error stating "Please check your username and password"

  Scenario: Valid Login
    Given User get into the salesforce application
    When User click on login for launch page
    And User selects the salesforce product for login
    And User provides username as "Admin"
    And User provides password as "admin123"
    And User click on login
    Then User should get access to portal with profilename "admin"