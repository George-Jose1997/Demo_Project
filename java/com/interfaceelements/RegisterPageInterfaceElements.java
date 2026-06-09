package com.interfaceelements;

public interface RegisterPageInterfaceElements {
	
	String Register_xpath="//a[text()='Register']";
	String userfirstname_id="customer.firstName";
	String userlastname_id="customer.lastName";
	String address_id="customer.address.street";
	String city_id="customer.address.city";
	String state_id="customer.address.state";
	String zipcode_id="customer.address.zipCode";
	String SSNnum_id="customer.ssn";
	String username_id="customer.username";
	String password_id="customer.password";
	String confrompass_id="repeatedPassword";
	String register_submit_button_xpath="//input[@value='Register']";
	

}
