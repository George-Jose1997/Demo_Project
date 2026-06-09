package com.runner;

import java.io.IOException;


import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.base.Base_Class;
import com.listener.ExtentReportSetup;
import com.listener.RetryListener;
import com.pageobjectmanager.PageObjectManager;
//import com.utility.ExcelUtils;
import com.testNG.ExcelData;
import com.listener.ReportITestListener;

@Listeners({RetryListener.class,ReportITestListener.class})

public class FrameWorkcompanyBasedRun extends Base_Class{
	
	
	PageObjectManager pageobjectmanager = new PageObjectManager();
	@BeforeSuite()
	public void extentReportStartUp() {

	    extentReportStart("D:\\Demo_Project\\Reports\\index.html");

	}
	@BeforeTest
	public void RegisterPage()
	{
		
	}
	@BeforeClass(groups= {"smoke"})
	//@Parameters({"browser","url"})
	public void setupBrowser()
	{
		 System.out.println("Browser Launch Thread ID : "+ Thread.currentThread().getId());
		 browserLaunch(pageobjectmanager.getfilereadermanager().getDataProperty("browser"));
		//browserLaunch(browser);
		get(pageobjectmanager.getfilereadermanager().getDataProperty("url"));
		//get(url);
	}

	@BeforeMethod
	public void launchUrl() 
	{
		
	}
	@Test(priority = 1, groups = {"smoke","sanity","regression"})
	public void registerTest()
	{
	    pageobjectmanager.getregisterpage().validRegister();
	}
	
	@Test(dataProvider = "loginData",priority=2,groups = {"smoke","sanity","regression"})
	public void loginTest(String username,String password) throws Throwable {
	    pageobjectmanager.getloginpage().login(username, password);
	    if (pageobjectmanager.getloginpage().isInternalErrorDisplayed()) {

	        System.out.println("Login failed for username: " + username);
	        Assert.fail("Login failed for username: " + username);
	    }
	    
	}
	//@Test(retryAnalyzer = ReTest_IRetryAnalyzer.class)
	@Test(priority=3,groups = {"smoke","regression"})
	public void AccountService() throws Throwable
	{
		ExtentReportSetup.extenttest.info("Contact Service Started");
		Assert.assertTrue(pageobjectmanager.getcontactservice().validContactService(ExtentReportSetup.extenttest));
//		ExtentReportSetup.extenttest.info("Contact page screenshot",MediaEntityBuilder
//		        .createScreenCaptureFromPath(takeScreenshot()).build());
	}

	@AfterMethod
	public void closeUrl() 
	{
		
	}
	@AfterClass(groups= {"smoke"})
	public void closebrowser()
	{
		driver.manage().deleteAllCookies();
	    closeBrowser();
	}
	@AfterTest
	public void tearDown()
	{
	    
	}

	@AfterSuite()
	public void extentReportTearDownMethod() throws IOException {

	    extentReportTearDown("D:\\Demo_Project\\Reports\\index.html");

	}

	@DataProvider(name = "loginData")
	public Object[][] loginData() throws Exception {

	    return ExcelData.getExcelData("D:\\Demo_Project\\src\\test\\resources\\ExcelData.xlsx",
	            "Sheet1");

	}

}
