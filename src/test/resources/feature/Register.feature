Feature: Register
  In order to use the crm application
  as a salesforce user
  I want to create a salesforce account

#  scenario with datatable
  @new
  Scenario: InvalidPhoneNumberErrorValidation
    Given User get into the salesforce application
    When User click on login for launch page
    And User selects the salesforce product for login
    And User click on try for free
    And User fill the form
      | firstName | lastName | jobTitle | employeesLabel   | companyName | countryLabel | email_address  |
      | john      | wick     | Manager  | 1 - 20 employees | Metlife     | India        | john@gmail.com |
    And User click on submit on final page
    Then User should get the error message "Enter a valid phone number"