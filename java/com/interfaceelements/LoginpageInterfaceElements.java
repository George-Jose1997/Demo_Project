package com.interfaceelements;

public interface LoginpageInterfaceElements {

	String username_name="username";
	String password_name="password";
	String login_xpath="//input[@type='submit' and @value='Log In']";
	String logout_xpath="//a[text()='Log Out']";
	String error_xpath="//p[]text()='An internal error has occurred and has been logged.'";
}
