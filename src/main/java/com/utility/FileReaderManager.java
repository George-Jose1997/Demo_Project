package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.junit.Assert;

public class FileReaderManager {
	
	private static  FileInputStream fileinputstream;
	private static Properties property;
	
	private static void setUpProperty() 
	{
		File file=new File("D:\\Demo_Project\\src\\main\\resources\\TestData.properties");
		try {
		fileinputstream=new FileInputStream(file);
		property=new Properties();
		property.load(fileinputstream);
		}
		catch(FileNotFoundException e)
		{
			Assert.fail("ERROR: DURING PROPERTYFILE LOADING ");
		}
		catch(Exception e)
		{
			Assert.fail("ERROR: DURING PROPERTYFILE READING ");
		}
	}
	public static String getDataProperty(String datavalue)
	{
		setUpProperty();
		String data=property.getProperty(datavalue);
		return data;
	}
	public static void main(String[]args)
	{
		System.out.println(getDataProperty("browser"));
	}

}
