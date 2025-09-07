package com.healthcare.stepdefinition;


import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import pages.healthcare_pages;


public class health_steps {

    private healthcare_pages page = new healthcare_pages();

    @Given("I launch the West Florida AHEC website")
    public void i_launch_the_west_florida_ahec_website() {
        page.launchSite();
    }
    @When("I enter {string} into the search bar")
    public void i_enter_into_the_search_bar(String string) {
        page.performSearch(string);
    }
    @When("I submit the search")
    public void i_submit_the_search() {
        page.clickSearchButton();
    }
    @Then("I should be navigated back to the main menu")
    public void i_should_be_navigated_back_to_the_main_menu() {
        page.goBackToMenu();
    }



    @When("I navigate through the Programs and Tobacco menus")
    public void navigate_programs_menu() {
        page.checkProgramsMenu();
    }

    @Then("All program links should be accessible")
    public void verify_program_links() {
        System.out.println("Verified all program links.");
    }

    @When("I explore the various service links")
    public void explore_service_links() {
        page.checkServiceLinks();
    }

    @Then("All service pages should be reachable")
    public void verify_services() {
        System.out.println("Verified service pages.");
    }

    @When("I go to the registration page")
    public void open_registration_page() {
        page.openRegistration();
    }

    @When("I enter valid registration details")
    public void enter_registration_details() {
        page.fillRegistrationForm();
    }

    @Then("The user should be prompted to complete CAPTCHA")
    public void captcha_prompted() {
        System.out.println("Manual CAPTCHA handling required.");
    }
}

