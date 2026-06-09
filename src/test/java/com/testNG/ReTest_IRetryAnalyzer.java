package com.testNG;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


public class ReTest_IRetryAnalyzer implements IRetryAnalyzer {
  
	private int  retrycount=0;
	private static final int Maxcount=5;
	
  
	@Override
  public boolean retry(ITestResult result) {
	if(retrycount<Maxcount)
	{
		retrycount++;
		return true;
	}
	return false;
  }
}
