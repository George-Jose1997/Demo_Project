package com.listener;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.base.Base_Class;

public class ReportITestListener extends Base_Class implements ITestListener {
	
	@Override
    public void onTestStart(ITestResult result) 
	{
//		 if (Base_Class.extentReports == null) {
//		        Base_Class.extentReportStart("D:\\Demo_Project\\Reports\\index.html");
//		    }

        ExtentReportSetup.extenttest = Base_Class.extentReports.createTest(result.getMethod().getMethodName());
	}

    @Override
    public void onTestSuccess(ITestResult result) 
    {

        //ExtentReportSetup.extenttest.pass(result.getMethod().getMethodName() + " : Test Pass");
    	 try {
    	 String path = takeScreenshot();

         if (path != null) {
             ExtentReportSetup.extenttest.pass(
                 result.getMethod().getMethodName() + " : Test Pass",
                 MediaEntityBuilder.createScreenCaptureFromPath(path).build()
             );
         } else {
             ExtentReportSetup.extenttest.pass(
                 result.getMethod().getMethodName() + " : Test Pass - Screenshot not captured"
             );
         }}
		 catch (IOException e) {
			e.printStackTrace();
		}
    }

    @Override
    public void onTestFailure(ITestResult result) {

        try {
            if (ExtentReportSetup.extenttest == null) {
                ExtentReportSetup.extenttest =
                    extentReports.createTest(result.getMethod().getMethodName());
            }

            ExtentReportSetup.extenttest.fail(result.getThrowable());

            String path = takeScreenshot();

            if (path != null) {
                ExtentReportSetup.extenttest.fail(
                    result.getMethod().getMethodName() + " : Test Fail",
                    MediaEntityBuilder.createScreenCaptureFromPath(path).build()
                );
            } 
        else {
                ExtentReportSetup.extenttest.fail(
                    result.getMethod().getMethodName() + " : Test Fail - Screenshot not captured because driver is null"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

    @Override
    public void onTestSkipped(ITestResult result) {

    	 if (ExtentReportSetup.extenttest == null) {
    	        ExtentReportSetup.extenttest =
    	            extentReports.createTest(result.getMethod().getMethodName());
    	    }

    	    ExtentReportSetup.extenttest.skip(
    	        result.getMethod().getMethodName() + " : Test Skipped"
    	    );
   }
}
