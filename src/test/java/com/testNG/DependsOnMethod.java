package com.testNG;

import org.testng.annotations.Test;

public class DependsOnMethod {
  @Test
  public void child() 
  {
	  System.out.println("child");
  }
  @Test(dependsOnMethods="child")
  public void smallage()
  {
	  System.out.println("smallage");
  }
  @Test(dependsOnMethods={"child","smallage"})
  public void tenager()
  {
	  System.out.println("Tenager");
  }
  @Test(dependsOnMethods = {"child", "smallage", "tenager"})
  public void Bachler()
  {
	  System.out.println("Bachler");
  }

}
