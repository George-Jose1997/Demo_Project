package com.testNG;

import org.testng.annotations.Test;

public class grouping {
  @Test(groups="smoke")
  public void login() 
  {
	  System.out.println("login");
  }
  @Test(groups="smoke")
  public void search()
  {
	  System.out.println("search");
  }
  @Test(groups="regression")
  public void deletecustomer()
  {
	  System.out.println("deletecustomer");
  }
}
