package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.Base_Class;
import com.interfaceelements.AccountServiceInterfaceElements;

public class ContactAccountService extends Base_Class implements AccountServiceInterfaceElements {
	
	@FindBy(xpath=contactservice_xpath)
	private WebElement contact;
	@FindBy(id=name_id)
	private WebElement name;
	@FindBy(id=email_id)
	private WebElement email;
	@FindBy(id=phone_id)
	private WebElement phone;
	@FindBy(id=message_id)
	private WebElement message;
	@FindBy(xpath=submit_xpath)
	private WebElement submit;
	@FindBy(xpath=text_xpath)
	private WebElement text;
	
	public ContactAccountService()
	{
		PageFactory.initElements(driver, this);
	}
	public boolean validContactService(ExtentTest extenttest) throws IOException
	{
		try
		{
		wait(5);
		click(contact);
		click(name);
		passInput(name,"Jose");
		click(email);
		passInput(email,"viswajosesk1997@gmail.com");
		click(phone);
		passInput(phone,"6380959023");
		click(message);
		passInput(message,"Hi, I need extra debit Limit");
		click(submit);
		//explicitlyWait(text,5);
		getText(text);
		
		extenttest.log(Status.PASS, "contact Sucessfully");
		}
		catch(Exception e)
		{
			extenttest.log(Status.FAIL, "contact Fail" + e.getMessage());
			return false;
		}
		return true;
	}
	public void clickContactLink()
	{
	    click(contact);
	}

	public void enterContactDetails()
	{
	    click(name);
	    passInput(name, "Jose");

	    click(email);
	    passInput(email, "viswajosesk1997@gmail.com");

	    click(phone);
	    passInput(phone, "6380959023");

	    click(message);
	    passInput(message, "Hi, I need extra debit Limit");
	}

	public void clickSubmitButton()
	{
	    click(submit);
	    
	}

	public void  getContactSuccessText()
	{
		//explicitlyWait(text,5);
	     //getText(text);
	     System.out.println("successfully");
	}
}
