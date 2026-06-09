package com.pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.LoginpageInterfaceElements;
import com.utility.FileReaderManager;

public class LoginPage extends Base_Class implements LoginpageInterfaceElements{
	
	
	@FindBy(name=username_name)
	private WebElement user;
	@FindBy(name=password_name)
	private WebElement pass;
	@FindBy(xpath=login_xpath)
	private WebElement login;
	@FindBy(xpath=logout_xpath)
	private WebElement logout;
	@FindBy(xpath=error_xpath)
	private WebElement error;
	
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	public void validLogin()
	{
		FileReaderManager data=new FileReaderManager();
		click(user);
		passInput(user,data.getDataProperty("loginusername"));
		click(pass);
		passInput(pass,data.getDataProperty("loginpassword"));
		click(login);
		
	}
	public void login(String Username, String Password)
	{
			//explicitlyWait(username,30);
			click(user);
			passInput(user, Username);
			click(pass);
		    passInput(pass, Password);
		   // explicitlyWait(login,30);
		    click(login);
		    navigateDriver("back");
		    user.clear();
		    pass.clear();
		    click(user);
		    //System.out.println("Status Pass");
		    //click(logout);
		    
	 }
	public boolean isInternalErrorDisplayed() {
		try {
	        return driver.findElement(By.xpath("//p[]text()='An internal error has occurred and has been logged.")).isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	} 
	public void enterUsername(String Username)
	{
	    click(user);
	    passInput(user, Username);
	}

	public void enterPassword(String Password)
	{
	    click(pass);
	    passInput(pass, Password);
	}

	public void clickLoginButton()
	{
	    click(login);
	    navigateDriver("back");
	}

	public void clearLoginFields()
	{
	    user.clear();
	    pass.clear();
	}

}
