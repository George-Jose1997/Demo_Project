package com.testNG;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelData {
  
  public static Object[][] getExcelData(String filePath,String sheetname)
	{
		Object[][] data=null;
		try (FileInputStream fis=new FileInputStream(filePath);
				Workbook workbook = new XSSFWorkbook(fis)){
			Sheet sheet=workbook.getSheet(sheetname);
			int totalRows = sheet.getLastRowNum();
			int totalCols = 2;

			data = new Object[totalRows][totalCols];

			for (int i = 1; i <= totalRows; i++) {
			    Row row = sheet.getRow(i);

			    for (int j = 1; j <= 2; j++) {
			        Cell cell = row.getCell(j);
			        data[i - 1][j - 1] = (cell == null) ? "" : cell.toString();
			    }
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
		
	}
}
