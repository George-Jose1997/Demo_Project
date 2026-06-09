@2
@smoke
Feature: Login Functionality
Scenario Outline: User Login with multiple data

Given User launches the browser for login 
When User enters username "<username>" 
And User enters password "<password>"  
And User clicks login button  
Then User should login successfully  

Examples:
      | username  | password          |
      | testtitan7 | Testtitan@12345* |
      | testtitan5 | Testtitan@12345* |
      | wronguser  | wrongpass        |
