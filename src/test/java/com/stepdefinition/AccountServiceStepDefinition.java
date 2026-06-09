package com.stepdefinition;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AccountServiceStepDefinition extends Base_Class
{
	PageObjectManager pageobjectmanager = new PageObjectManager();
	
	@Given("User launches the browser for account service")
    public void user_launches_the_browser_for_account_service() {
        browserLaunch(pageobjectmanager.getfilereadermanager().getDataProperty("browser"));
        get(pageobjectmanager.getfilereadermanager().getDataProperty("url"));
    }
	
	@When("User register into application for account service")
	public void user_register_into_application_for_account_service() {
	    pageobjectmanager.getregisterpage().clickRegisterLink();
	    pageobjectmanager.getregisterpage().enterRegistrationDetails();
	    pageobjectmanager.getregisterpage().clickRegisterButton();
	}

    @And("User login into application for account service")
    public void user_login_into_application_for_account_service() {
        pageobjectmanager.getloginpage().enterUsername("testtitan7");
        pageobjectmanager.getloginpage().enterPassword("Testtitan@12345*");
        pageobjectmanager.getloginpage().clickLoginButton();
    }

    @And("User click contact link")
    public void user_click_contact_link() {
        pageobjectmanager.getcontactservice().clickContactLink();
    }

    @And("User enters contact details")
    public void user_enters_contact_details() {
        pageobjectmanager.getcontactservice().enterContactDetails();
    }

    @And("User click contact submit button")
    public void user_click_contact_submit_button() {
        pageobjectmanager.getcontactservice().clickSubmitButton();
    }

    @Then("Contact account service should be successfull")
    public void contact_service_should_be_successful() {
        pageobjectmanager.getcontactservice().getContactSuccessText();
    	//System.out.println("successful");
    }
	}
