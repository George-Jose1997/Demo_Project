package com.testNG;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import com.base.Base_Class;

public class CrossBrowserTesting extends Base_Class{
	@Test
	private void chrome()
	{
		browserLaunch("Chrome");
		get("https://www.google.com/");
		System.out.println("BROWSER ID: "+ Thread.currentThread().getId());
		terminate();
	}
	@Ignore
	@Test
	private void firefox()
	{
		browserLaunch("Edge");
		get("https://www.google.com/");
		System.out.println("BROWSER ID: "+ Thread.currentThread().getId());
		terminate();
	}
	@Test(enabled = false)
	private void edge()
	{
		browserLaunch("Firefox");
		get("https://www.google.com/");
		System.out.println("BROWSER ID: "+ Thread.currentThread().getId());
		terminate();
	}
}

