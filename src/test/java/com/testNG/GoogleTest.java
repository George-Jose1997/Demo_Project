package com.testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class GoogleTest {
	
	WebDriver driver;
	@BeforeTest
	public void beforeTest()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
	}

	@AfterTest
	public void afterTest()
	{
		driver.quit();
	}
	@Test(retryAnalyzer = ReTest_IRetryAnalyzer.class)
	public void testMethod()
	{
		String title=driver.getTitle();
		assertEquals(title, "Google");
	}
}