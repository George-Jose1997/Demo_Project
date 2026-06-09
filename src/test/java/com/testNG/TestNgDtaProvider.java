package com.testNG;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class TestNgDtaProvider {
  @Test(dataProvider = "logindata")
  public void f(String n, String s) {
	  
	  System.out.println(n);
	  System.out.println(s);
  }

  @DataProvider(name="logindata")
  public Object[][] getdp() {
    return new Object[][] {
      new Object[] { "admin", "a" },
      new Object[] { "newadmin", "b" },
    };
  }
}
