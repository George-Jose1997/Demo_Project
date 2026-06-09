package com.stepdefinition;

import org.testng.Assert;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition extends Base_Class {
	
	 PageObjectManager pageobjectmanager = new PageObjectManager();
	 
	 @Given("User launches the browser for login")
	    public void user_launches_the_browser_for_login() {
	        browserLaunch(pageobjectmanager.getfilereadermanager().getDataProperty("browser"));
	        get(pageobjectmanager.getfilereadermanager().getDataProperty("url"));
	    }

	    @When("User enters username {string}")
	    public void user_enter_username(String username) {
	    	if(username.isEmpty()) {
	            log.warn("Username value is empty in Feature File");
	        }

	        pageobjectmanager.getloginpage().enterUsername(username);
	    }

	    @And("User enters password {string}")
	    public void user_enter_password(String password) {
	        pageobjectmanager.getloginpage().enterPassword(password);
	    }

	    @And("User clicks login button")
	    public void user_click_login_button() 
	    {
	    	try {

	    	    pageobjectmanager.getloginpage().clickLoginButton();

	    	}
	    	catch(Exception e) {

	    		log.error("Unable to Click Login Button", e);
	    	    Assert.fail("Unable to Click Login Button");
	    	}
	    }

	    @Then("User should login successfully")
	    public void user_should_login_successfully() {
	        System.out.println("Login Successful");
	    }
	}


