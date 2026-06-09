package com.base;

import java.awt.Desktop;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Base_Class {
	
	public static WebDriver driver;
	public static ExtentReports extentReports;
	public static File file;
	public static Logger log =LogManager.getLogger(Base_Class.class);
	
	protected static WebDriver browserLaunch(String browsername)
	{
		try 
		{
		if(browsername.equalsIgnoreCase("Chrome"))
		{
			driver= new ChromeDriver();
		}
		else if(browsername.equalsIgnoreCase("Edge"))
		{
			WebDriverManager.edgedriver().setup();
		    driver = new EdgeDriver();
		}
		else if(browsername.equalsIgnoreCase("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING BROWSER LAUNCHING");
		}
		driver.manage().window().maximize();
		return driver;
		}
	protected static void wait(int num)
	{
		try
		{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(num));
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING IMPLICITY WAIT");
		}
	}
	protected static void explicitlyWait(WebElement element,int num)
	{
		try
		{
			WebDriverWait wt=new WebDriverWait(driver,Duration.ofSeconds(num));
			wt.until(ExpectedConditions.elementToBeClickable(element));
			//wt.until(ExpectedConditions.invisibilityOf(element));
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING EXPLICITY WAIT");
		}
	}
	protected static void get(String URL)
	{
		try
		{
			driver.get(URL);
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING GET URL");
		}
	}
	protected static void passInput(WebElement element,String value)
	{
		try
		{
			element.sendKeys(value);
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING PASSINPUT VALUE PASSING");
		}
	}
	protected static void click(WebElement element)
	{
		try
		{
			element.click();
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING CLICK ELEMENT");
		}
	}
	protected static void getOption(WebElement element)
	{
		try
		{
			Select select=new Select(element);
			List<WebElement> getoption=select.getOptions();
			for(WebElement option:getoption)
			{
				String text=option.getText();
				System.out.println(text);
			}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING GETOPTION");
		}
	}
	protected static void select(WebElement element,String Value,String type)
	{
		try
		{
		Select select=new Select(element);
		if(type.equalsIgnoreCase("text"))
		{
			select.selectByVisibleText(Value);
		}
		else if(type.equalsIgnoreCase("index"))
		{
			select.selectByIndex(Integer.parseInt(Value));
		}
		else if(type.equalsIgnoreCase("value")) 
		{
			select.selectByValue(Value);
		}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING SELECT DROPDOWN OPTION");
		}
	}
	protected static void deselect(WebElement element,String Value,String type)
	{
		try
		{
		Select select=new Select(element);
		if(type.equalsIgnoreCase("text"))
		{
			select.deselectByVisibleText(Value);
		}
		else if(type.equalsIgnoreCase("index"))
		{
			select.deselectByIndex(Integer.parseInt(Value));
		}
		else if(type.equalsIgnoreCase("value")) 
		{
			select.deselectByValue(Value);
		}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING DESELECT DROPDOWN OPTION");
		}
	}
	protected static void allSelectOption(WebElement element)
	{
		Select select=new Select(element);
		try
		{
			List<WebElement>opt=select.getAllSelectedOptions();
			for(WebElement option:opt)
			{
				String all=option.getText();
				System.out.println("All Selected Options:"+all);
			}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING aLL SELECTED OPTION");
		}
	}
	protected static void firstSelectOption(WebElement element)
	{
		Select select=new Select(element);
		try 
		{
			WebElement first=select.getFirstSelectedOption();
			String opt=first.getText();
			System.out.println("First Select option:"+opt);
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING FIRST SELECT OPTION");
		}
	}
	protected static void deSelectAll(WebElement element)
	{
		Select select=new Select(element);
		try 
		{
			select.deselectAll();
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING DESELECT ALL OPTION");
		}
	}
	protected static void multipleOption(WebElement element)
	{
		Select select=new Select(element);
		try
		{
			boolean check=select.isMultiple();
			System.out.println("Is Multiple Option"+check);
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING IS MULTIPLE OPTION");
		}
	}
	protected static void elementCheckIn(WebElement element, String type)
	{
		try
		{
			if(type.equalsIgnoreCase("isEnabled"))
			{
				boolean Enabled=element.isEnabled();
				System.out.println("Is Enabled:"+Enabled);
			}
			else if(type.equalsIgnoreCase("isDisplayed"))
			{
				boolean Displayed=element.isDisplayed();
				System.out.println("Is Displayed:"+Displayed);
			}
			else if(type.equalsIgnoreCase("isSelected"))
			{
				boolean Selected=element.isSelected();
				System.out.println("Is Selected:"+Selected);
			}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING WEB ELEMENT METHOD LAUNCHING");
		}
	}
	protected static void closeBrowser() 
	{
		try
		{
			driver.close();
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING BROWSER CLOSEING");
		}
	}
	protected static void terminate() 
	{
		try
		{
			driver.quit();;
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING BROWSER QUITING OR TERMINATING");
		}
	}
	protected static void alertMessage(String type)
	{
		Alert alert=driver.switchTo().alert();
		try
		{
			if(type.equalsIgnoreCase("simple"))
			{
				alert.accept();
			}
			else if(type.equalsIgnoreCase("confirm"))
			{
				alert.dismiss();
			}
			else if(type.equalsIgnoreCase("prompt"))
			{
				alert.sendKeys(type);
				alert.accept();
			}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING ALERT MODE");
		}
	}
	protected static void navigateDriver(String type)
	{
		try
		{
			if(type.equalsIgnoreCase("back"))
			{
				driver.navigate().back();
			}
			else if(type.equalsIgnoreCase("forward"))
			{
				driver.navigate().forward();
			}
			else if(type.equalsIgnoreCase("refresh"))
			{
				driver.navigate().refresh();
			}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING NAVIGATE DRIVER");
		}	
	}
	protected static void navigateToUrl(String type)
	{
		try
		{
			driver.navigate().to(type);
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING NAVIGATE TO URL");
		}
	}
	protected static void getDetails(String type)
	{
		try
		{
			if(type.equalsIgnoreCase("getTittle"))
			{
				String title=driver.getTitle();
				System.out.println("Tittle:"+title);
			}
			else if(type.equalsIgnoreCase("getCurrentUrl"))
			{
				String url=driver.getCurrentUrl();
				System.out.println("Current URL:"+url);
			}
			else if(type.equalsIgnoreCase("getPagesource"))
			{
				String page=driver.getPageSource();
				System.out.println("Current URL:"+page);
			}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING GET DETAIL BROWSER");
		}
	}
	protected static void getText(WebElement element)
	{
		try
		{
			String text=element.getText();
			System.out.println(text);
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING GETTEXT ELEMENT");
		}
	}
	protected static void getAttribute(WebElement element,String attributename)
	{
		try
		{
			String value=element.getAttribute(attributename);
			System.out.println("Attribute Name:"+value);
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING GETATTRIBUTE VALUE");
		}
	}
	protected static void actionEvent(WebElement element,String type)
	{
		try
		{
			Actions action=new Actions(driver);
			if(type.equalsIgnoreCase("click"))
			{
				action.click(element).perform();
			}
			else if(type.equalsIgnoreCase("ContextClick"))
			{
				action.contextClick(element).perform();
			}
			else if(type.equalsIgnoreCase("doubleClick"))
			{
				action.doubleClick(element).perform();
			}
			else if(type.equalsIgnoreCase("MoveToElement"))
			{
				action.moveToElement(element).perform();
			}
			else if(type.equalsIgnoreCase("ClickandHold"))
			{
				action.clickAndHold(element).perform();
			}
			else if(type.equalsIgnoreCase("release"))
			{
				action.release(element).perform();
			}
		}
		catch(Exception e) {
			Assert.fail("ERROR: DURING ACTION EVENT");
		}
	}
	protected static void dragAndDrop(WebElement source,WebElement destination)
	{
		try
		{
			Actions action=new Actions(driver);
			action.dragAndDrop(source, destination).perform();;
		}
		catch(Exception e) 
		{
			Assert.fail("ERROR: DURING DRAG AND DROP");
		}
	}
	protected static void dradAndDropBy(WebElement source,int x,int y)
	{
		try
		{
			Actions action=new Actions(driver);
			action.dragAndDropBy(source, x, y).perform();;
		}
		catch(Exception e) 
		{
			Assert.fail("ERROR: DURING DRAG AND DROP BY VALUE");
		}
	}
	protected static void robotAction(String type)
	{
		try
		{
			Robot robot=new Robot();
			if(type.equalsIgnoreCase("Enter"))
			{
				robot.keyPress(KeyEvent.VK_ENTER);
				robot.keyRelease(KeyEvent.VK_ENTER);
			}
			else if (type.equalsIgnoreCase("Down")) 
			{
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
			} else if (type.equalsIgnoreCase("Upper")) {
				robot.keyPress(KeyEvent.VK_UP);
				robot.keyRelease(KeyEvent.VK_UP);
			} else if (type.equalsIgnoreCase("PageDown")) {
				robot.keyPress(KeyEvent.VK_PAGE_DOWN);
				robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
			} else if (type.equalsIgnoreCase("PageUp")) {
				robot.keyPress(KeyEvent.VK_PAGE_UP);
				robot.keyRelease(KeyEvent.VK_PAGE_UP);
			}
		} catch (Exception e) {
			Assert.fail("ERROR : DURING ROBOT ACTION");
		}
	}
	protected static void screenshot(String path)
	{
		try
		{
			Date currentdate=new Date();
			String dateFile=currentdate.toString().replace(" ", "_").replace(":", "_");
			TakesScreenshot ts= (TakesScreenshot) driver;
			File source=ts.getScreenshotAs(OutputType.FILE);
			FileHandler.copy(source,new File(path+dateFile+".png"));
		}
		catch (Exception e) {
			Assert.fail("ERROR : DURING SCREENSHOT CAPTURE");
		}
	}
	protected static void switchFrame(WebElement element,String type)
	{
		try
		{
			if(type.equalsIgnoreCase("switchframe"))
			{
				driver.switchTo().frame(element);
			}
			else if (type.equalsIgnoreCase("ParentFrame")) 
			{
				driver.switchTo().parentFrame();
			} else if (type.equalsIgnoreCase("DefaultContent")) 
			{
				driver.switchTo().defaultContent();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : DURING SWITCH TO FRAME");
		}
	}
	protected static void javaScriptExecuter(WebElement element,String type)
	{
		try
		{
			JavascriptExecutor js= (JavascriptExecutor) driver;
			if(type.equalsIgnoreCase("Scrollup"))
			{
				js.executeScript(type);
			}
			else if (type.equalsIgnoreCase("Scrolldown")) 
			{
				js.executeScript(type);
			} 
			else if (type.equalsIgnoreCase("click")) 
			{
				js.executeScript("arguments[0].click();", element);
			} 
			else if (type.equalsIgnoreCase("ScrollIntoView")) 
			{
				js.executeScript("arguments[0].scrollIntoView();", element);
			} 
			else if (type.equalsIgnoreCase("Sendkeys")) 
			{
				js.executeScript(type);
			}
		} catch (Exception e) {
			Assert.fail("ERROR : DURING JAVASCRIPTEXECUTER");
		}
	}
	protected static void validation(String expected,String actual)
	{
		try
		{
			Assert.assertEquals(expected, actual);
		}
		catch (Exception e) {
			Assert.fail("ERROR : DURING JAVASCRIPTEXECUTER");
		}
	}
	
	public static void extentReportStart(String location) {
		try {
			extentReports = new ExtentReports();
			file = new File(location);
			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
			extentReports.attachReporter(sparkReporter);
			extentReports.setSystemInfo("OS", System.getProperty("java.version"));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCCUR DURING EXTENTREPORTSTART");
		}
	}
	
	public static void extentReportTearDown(String location) throws IOException {
		try {
			extentReports.flush();
			file = new File(location);
			Desktop.getDesktop().browse((file).toURI());
		} catch (Exception e) {
			Assert.fail("ERROR : OCCCUR DURING EXTENTREPORTTEARDOWN");
		}
	}
	
	public String takeScreenshot() throws IOException {
		 if (driver == null) 
		 {
		        return null;
		 }
		
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
		File scrfile = screenshot.getScreenshotAs(OutputType.FILE);
		File destfile = new File("./Screenshort/Screenshort" + "_" + timeStamp + ".png");
		FileUtils.copyFile(scrfile, destfile);
		return destfile.getAbsolutePath();
	}
}
	


