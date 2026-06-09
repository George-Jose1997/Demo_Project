package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = {
	    		"src/test/resources/features/Register.feature",
	            "src/test/resources/features/Login.feature",
	            "src/test/resources/features/AccountService.feature"},
	    glue = {"com.stepdefinition","com.hooks"},
	    		plugin = {
	    			    "pretty",
	    			    "html:target/cucumber-reports/cucumber.html",
	    			    "json:target/cucumber-reports/cucumber.json",
	    			    "junit:target/cucumber-reports/cucumber.xml",
	    			    "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
	    			    "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	    			},
	    monochrome = true,
	    dryRun = false,
	    tags="@smoke"
	)
public class cucumberTestRunner extends AbstractTestNGCucumberTests {

}
