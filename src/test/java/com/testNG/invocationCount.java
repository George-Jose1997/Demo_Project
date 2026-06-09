package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.base.Base_Class;

public class invocationCount extends Base_Class {
  @Test(invocationCount=5)
  public void login() 
  {
	  	browserLaunch("Chrome");
		get("https://parabank.parasoft.com/parabank/login");
		WebElement user=driver.findElement(By.name("username"));
		user.click();
		user.sendKeys("jose");
		WebElement pass=driver.findElement(By.name("password"));
		pass.click();
		pass.sendKeys("qwwer567");
		WebElement login=driver.findElement(By.xpath("//input[@type='submit' and @value='Log In']"));
		click(login);
		closeBrowser();
  }
}
