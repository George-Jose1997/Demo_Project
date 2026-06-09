package com.utility;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static Object[][] getExcelData() throws Exception {

        FileInputStream fis =new FileInputStream("D:\\Demo_Project\\src\\test\\resources\\ExcelData.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        XSSFSheet sheet = workbook.getSheet("Sheet1");

        int rows = sheet.getLastRowNum();

        Object[][] data = new Object[rows][2];

        for (int i = 1; i <= rows; i++) {

            data[i - 1][0] = sheet.getRow(i).getCell(1).toString(); // Username
            data[i - 1][1] = sheet.getRow(i).getCell(2).toString(); // Password
        }

        workbook.close();
        fis.close();

        return data;
    }
}