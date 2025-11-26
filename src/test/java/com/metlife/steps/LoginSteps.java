package com.metlife.steps;

import com.metlife.hooks.AutomationHooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

public class LoginSteps {

    @Given("User get into the salesforce application")
    public void user_get_into_the_salesforce_application() {
//        AutomationHooks.driver.get("https://www.salesforce.com/in/");
    }
    @When("User click on login for launch page")
    public void user_click_on_login_for_launch_page() {

    }
    @When("User selects the salesforce product for login")
    public void user_selects_the_salesforce_product_for_login() {

    }
    @When("User provides username as {string}")
    public void user_provides_username_as(String username) {
//        AutomationHooks.driver.findElement(By.name("username")).sendKeys(username);
    }
    @When("User provides password as {string}")
    public void user_provides_password_as(String password) {

    }
    @When("User click on login")
    public void user_click_on_login() {

    }
    @Then("User should get error stating {string}")
    public void user_should_get_error_stating(String expectedError) {

    }

    @Then("User should get access to portal with profilename {string}")
    public void user_should_get_access_to_portal_with_profilename(String expectedValue) {

    }
}
