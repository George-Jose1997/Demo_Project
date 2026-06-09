package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base_Class;

public class test1 extends Base_Class{
	
public static void main(String[]args)
	{
		browserLaunch("Chrome");
		get("https://www.facebook.com/");
		WebElement element=driver.findElement(By.name("email"));
		click(element);
		passInput(element,"jose");
		WebElement pass=driver.findElement(By.name("pass"));
		click(pass);
		passInput(pass,"abcdefg");
		WebElement button=driver.findElement(By.xpath("//span[text()='Log in']"));
		click(button);
		navigateToUrl("https://www.truist.com/");
		navigateDriver("back");
		navigateDriver("forward");
		navigateDriver("refresh");
		//closeBrowser();
		terminate();
		
	}

}
