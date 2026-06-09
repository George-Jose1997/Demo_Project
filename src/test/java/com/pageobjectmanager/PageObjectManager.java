package com.pageobjectmanager;

import com.pageobjectmodel.ContactAccountService;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.RegisterPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	private LoginPage loginpage;
	private RegisterPage registerpage;
	private FileReaderManager filereadermanager;
	private ContactAccountService contactaccountservice;
	
	public LoginPage getloginpage()
	{
		if(loginpage==null)
		{
			loginpage=new LoginPage();
		}
		return loginpage;
	}
	public FileReaderManager getfilereadermanager()
	{
		if(filereadermanager==null) {
		filereadermanager= new FileReaderManager(); 
		}
		return filereadermanager;
	}
	
	public RegisterPage getregisterpage()
	{
		if(registerpage==null)
		{
			registerpage=new RegisterPage();
		}
		return registerpage;
	}
	
	public ContactAccountService getcontactservice()
	{
		if(contactaccountservice==null)
		{
			contactaccountservice = new ContactAccountService();
		}
		return contactaccountservice;
	}

}
