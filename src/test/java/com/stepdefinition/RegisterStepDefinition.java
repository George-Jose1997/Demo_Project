package com.stepdefinition;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterStepDefinition extends Base_Class{
	
	PageObjectManager pageobjectmanager = new PageObjectManager();
	
	@Given("User launches the browser")
	public void User_launches_the_browser()
	{
		browserLaunch(pageobjectmanager.getfilereadermanager().getDataProperty("browser"));
		get(pageobjectmanager.getfilereadermanager().getDataProperty("url"));
		                         
	}
	@When("User navigate the Register Page")
    public void user_navigate_the_register_page() 
	{
		pageobjectmanager.getregisterpage().clickRegisterLink();
    }

    @And("User Enters valid registration details")
    public void user_enters_valid_registration_details() 
    {
    	 pageobjectmanager.getregisterpage().enterRegistrationDetails();
    }
    

    @And("User click the registration button")
    public void user_click_the_registration_button() 
    {
    	pageobjectmanager.getregisterpage().clickRegisterButton();
    }

    @Then("User should be registered successfully")
    public void user_should_be_registered_successfully() 
    {
    	System.out.println("Registration Successful");
    }

}
