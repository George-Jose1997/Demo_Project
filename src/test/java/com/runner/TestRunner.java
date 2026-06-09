package com.runner;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ExcelUtils;

public class TestRunner extends Base_Class {
	
	public static void main(String[]args) throws Throwable
	{
		PageObjectManager pageobjectmanager=new PageObjectManager();
		browserLaunch(pageobjectmanager.getfilereadermanager().getDataProperty("browser"));
		get(pageobjectmanager.getfilereadermanager().getDataProperty("url"));
		pageobjectmanager.getregisterpage().validRegister();
		//pageobjectmanager.getloginpage().validLogin(); ---->DATA_PROPERTY USED 
		//pageobjectmanager.getloginpage().login(username, password);
		Object[][] data = ExcelUtils.getExcelData(); 
	
	    for(int i = 0; i < data.length; i++)
	    {
	    	
	    	String username = data[i][0].toString();
	        String password = data[i][1].toString();	

	        pageobjectmanager.getloginpage().login(username, password);
	        
	    }
	    //pageobjectmanager.getcontactservice().validContactService();
	}

}
  