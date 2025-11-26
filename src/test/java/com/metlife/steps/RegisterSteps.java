package com.metlife.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

public class RegisterSteps {
    @When("User click on try for free")
    public void user_click_on_try_for_free() {

    }
    @When("User fill the form")
    public void user_fill_the_form(DataTable dataTable) {
        List<Map<String,String>> list=dataTable.asMaps();

        System.out.println(list.get(0).get("firstName"));
        System.out.println(list.get(0).get("lastName"));
        System.out.println(list.get(0).get("jobTitle"));
        System.out.println(list.get(0).get("employeesLabel"));
        System.out.println(list.get(0).get("companyName"));
        System.out.println(list.get(0).get("countryLabel"));
        System.out.println(list.get(0).get("email_address"));


    }
    @When("User click on submit on final page")
    public void user_click_on_submit_on_final_page() {

    }
    @Then("User should get the error message {string}")
    public void user_should_get_the_error_message(String expectedError) {

    }
}
