package com.hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.base.Base_Class;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.qameta.allure.Attachment;

public class Hooks extends Base_Class{
	
	@Attachment(value = "Failure Screenshot",
            type = "image/png")
public byte[] attachScreenshot() {

    return ((TakesScreenshot) driver)
            .getScreenshotAs(OutputType.BYTES);
}
	@After
    public void tearDown(Scenario scenario) {
		if(scenario.isFailed())
	    {
	        byte[] screenshot =
	            ((TakesScreenshot)driver)
	            .getScreenshotAs(OutputType.BYTES);

	        scenario.attach(
	            screenshot,
	            "image/png",
	            "Failure Screenshot");
	    }

	    driver.quit();
    }

}
