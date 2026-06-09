package com.testNG;

import org.testng.annotations.Test;

public class TestNgPriority {
  @Test(priority=-1)
  public static void alphabet1() 
  {
	  System.out.println("abc");
  }
  @Test(priority=1)
  public static void alphabet2() 
  {
	  System.out.println("def");
  }
  @Test(priority=2)
  public static void blphabet3() 
  {
	  System.out.println("ghi");
  }
  @Test(priority=2)
  public static void alphabet4() 
  {
	  System.out.println("jkl");
  }
 
}
