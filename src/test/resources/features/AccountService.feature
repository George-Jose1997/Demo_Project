@3
@smoke
Feature: Account Service Functionality 
Scenario: User contact service successfully
Given User launches the browser for account service 
When User register into application for account service  
And User login into application for account service  
And User click contact link  
And User enters contact details 
And User click contact submit button  
Then Contact account service should be successfull 
