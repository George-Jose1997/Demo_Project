package com.testNG;

import org.testng.annotations.Test;

public class GroupsofGroups {
  
  @Test(groups = {"smoke","regression"})
  public void login() 
  {
	 System.out.println("login"); 
  }

  @Test(groups = {"sanity","regression"})
  public void search() 
  {
	  System.out.println("search");
  }

  @Test(groups = {"regression"})
  public void payment() 
  {
	  System.out.println("payment");
  }
  }

