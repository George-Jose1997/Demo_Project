package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.base.Base_Class;

public class ParameterTest extends Base_Class {
  
  @Test(enabled = false)
  @Parameters({"Username","Password"})
  public void login(String Username, String Password)
		{
			browserLaunch("Chrome");
			get("https://parabank.parasoft.com/parabank/login");
			WebElement user=driver.findElement(By.name("username"));
			user.click();
			user.sendKeys(Username);
			WebElement pass=driver.findElement(By.name("password"));
			pass.click();
			pass.sendKeys(Password);
			WebElement login=driver.findElement(By.xpath("//input[@type='submit' and @value='Log In']"));
			click(login);
			closeBrowser();
			
			    
		}
  }

