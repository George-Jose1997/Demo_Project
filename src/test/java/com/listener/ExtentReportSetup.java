package com.listener;

import java.io.IOException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentTest;
import com.base.Base_Class;


public class ExtentReportSetup {
	
	public static ExtentTest extenttest;

    @BeforeSuite
    public void extentTestReportStartup() {
        Base_Class.extentReportStart("./Reports/ExtentReport.html");
    }

    @AfterSuite
    public void extentReportEnd() throws IOException {
        Base_Class.extentReportTearDown("./Reports/ExtentReport.html");
    }
}