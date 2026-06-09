package com.testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class SimpleAnnotationsExplain {
  @Test
  public void ExecuteTest() {
	  
	 System.out.println("Execute Test");
  }
  @BeforeMethod
  public void loginfunction() {
	  System.out.println("LogIn Function");
  }

  @AfterMethod
  public void Logoutfunction() {
	  System.out.println("Logut Function");
  }

  @BeforeClass
  public void browserLaunch() {
	  System.out.println("BrowserLaunch");
  }

  @AfterClass
  public void closeBrowser() {
	  System.out.println("Close Brower");
  }

  @BeforeTest
  public void Configureread() {
	  System.out.println("configure read");
  }

  @AfterTest
  public void datacleanup() {
	  System.out.println("Data Clean up");
  }

  @BeforeSuite
  public void ExtentReportSetup() {
	  System.out.println("Extent Report Setup");
	  
  }

  @AfterSuite
  public void Reportgenerate() {
	  System.out.println("report generate");
  }

}
