package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.RegisterPageInterfaceElements;
import com.utility.FileReaderManager;

public class RegisterPage extends Base_Class implements RegisterPageInterfaceElements {
	
	@FindBy(xpath=Register_xpath)
	private WebElement register;
	@FindBy(id=userfirstname_id)
	private WebElement firstname;
	@FindBy(id=userlastname_id)
	private WebElement lastname;
	@FindBy(id=address_id)
	private WebElement address;
	@FindBy(id=city_id)
	private WebElement city;
	@FindBy(id=state_id)
	private WebElement state;
	@FindBy(id=zipcode_id)
	private WebElement zipcode;
	@FindBy(id=SSNnum_id)
	private WebElement ssnnum;
	@FindBy(id=username_id)
	private WebElement username;
	@FindBy(id=password_id)
	private WebElement password;
	@FindBy(id=confrompass_id)
	private WebElement conformpass;
	@FindBy(xpath=register_submit_button_xpath)
	private WebElement regsubmit;

	public RegisterPage()
	{
		PageFactory.initElements(driver, this);
	}
	//------->TestNg Method
	public void validRegister()
	{
		click(register);
		click(firstname);
		passInput(firstname,"viswa");
		click(lastname);
		passInput(lastname,"georege");
		click(address);
		passInput(address,"5/5,veerapandinager");
		click(city);
		passInput(city,"chennai");
		click(state);
		passInput(state,"tamilnadu");
		click(zipcode);
		passInput(zipcode,"628653");
		click(ssnnum);
		passInput(ssnnum,"12345567889");
		click(username);
		passInput(username,"testtitan4");
		click(password);
		passInput(password,"Testtitan@12345*");
		click(conformpass);
		passInput(conformpass,"Testtitan@12345*");
		click(regsubmit);
		navigateDriver("back");
	}
	public void clickRegisterLink()
	{
	    click(register);
	}
	public void enterRegistrationDetails()
	{
	    click(firstname);
	    passInput(firstname,"viswa");

	    click(lastname);
	    passInput(lastname,"george");

	    click(address);
	    passInput(address,"5/5, veerapandinager");

	    click(city);
	    passInput(city,"chennai");

	    click(state);
	    passInput(state,"tamilnadu");

	    click(zipcode);
	    passInput(zipcode,"628653");

	    click(ssnnum);
	    passInput(ssnnum,"12345567889");

	    click(username);
	    passInput(username,"testtitan7");

	    click(password);
	    passInput(password,"Testtitan@12345*");

	    click(conformpass);
	    passInput(conformpass,"Testtitan@12345*");
	}
	public void clickRegisterButton()
	{
	    click(regsubmit);
	    navigateDriver("back");
	}
}
