package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Readexcelintegration {

	
	public static String[][] getexceldata() {

		String filelocation = "./testdatas/login-datas.xlsx";

		FileInputStream fis = null;
		try {
			fis = new FileInputStream(filelocation);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}// Used only if file issue occurs
		XSSFWorkbook wbook = null;
		try {
			wbook = new XSSFWorkbook(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		XSSFSheet sheet = wbook.getSheetAt(0);
		int rows = sheet.getLastRowNum(); // To get no of rows excluding header
		System.err.println("No of rows:" + rows);

		int physicalrows = sheet.getPhysicalNumberOfRows();// To get no of rows including header
		System.err.println("No of physical rows:" + physicalrows);

		int lastcellnum = sheet.getRow(0).getLastCellNum();// To get last cell value
		System.err.println("LastCellnum:" + lastcellnum);
		
		
        String [][] data =new String[rows][lastcellnum];
		for (int i = 1; i <=rows; i++) {
			XSSFRow row = sheet.getRow(i);
			for (int j = 0; j < lastcellnum; j++) {
				XSSFCell column = row.getCell(j);
				DataFormatter format = new DataFormatter(); //-->Used to convert other datatypes to string anyways we need to pass string type to sendkeys method.
				String formattedvalue =format.formatCellValue(column);
//				String Value = column.getStringCellValue(); -->Throws error if the data contains other type of datatypes
//				System.out.println(formattedvalue);
				data[i-1][j]=formattedvalue;

			}
		}
		try {
			wbook.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			fis.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return data;
	}
	

}
