package com.testNG;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.base.Base_Class;
import com.utility.ExcelUtils;

public class NewDataProvider extends Base_Class {
  @Test(dataProvider="logindata")
  public void getlogin(String user,String pass) 
  {
	  browserLaunch("Chrome");
	  get("https://parabank.parasoft.com/parabank/login");
	  driver.findElement(By.name("username")).sendKeys(user);
	  driver.findElement(By.name("password")).sendKeys(pass);
	  driver.findElement(By.xpath("//a[text()='Log Out']")).click();
  }
  @DataProvider(name="logindata")
  
	  public Object[][] data() throws Throwable{
	  //String filepath=System.getProperty("user.dir")+"D:\\Demo_Project\\src\\test\\resources\\ExcelData.xlsx";
	  //String sheetname="Sheet1";
		  return ExcelUtils.getExcelData();
	  }
  }

