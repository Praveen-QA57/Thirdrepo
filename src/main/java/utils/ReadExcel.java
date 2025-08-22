package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

	public static void main(String[] args) throws IOException {
		// Locate the file
		// Locate the workbook & sheet
		// Read data from cells(Rows & Column)
		// Close the resource

		// locate file
		String filelocation = "./testdatas/login-datas.xlsx";

//		locate the workbook & sheet
//		XSSFWorkbook wbook = new XSSFWorkbook(filelocation);
		// Use FileInputStream to avoid file locking issues --> if file issues occurs
		FileInputStream fis = new FileInputStream(filelocation);// Used only if file issue occurs
		XSSFWorkbook wbook = new XSSFWorkbook(fis);

		XSSFSheet sheet = wbook.getSheetAt(0);

		// read data from cells
//		XSSFRow row =sheet.getRow(1);
//		XSSFCell column = row.getCell(1);
//		String Value =column.getStringCellValue();
//		System.out.println(Value);
		int rows = sheet.getLastRowNum(); // To get no of rows excluding header
		System.err.println("No of rows:" + rows);

		int physicalrows = sheet.getPhysicalNumberOfRows();// To get no of rows including header
		System.err.println("No of physical rows:" + physicalrows);

		int lastcellnum = sheet.getRow(0).getLastCellNum();// To get last cell value
		System.err.println("LastCellnum:" + lastcellnum);

		// static way
//		for(int i=1;i<=2;i++) {
//		XSSFRow row =sheet.getRow(i);
//		for (int j = 0; j < 2; j++) {
//			XSSFCell column = row.getCell(j);
//			String Value = column.getStringCellValue();
//			System.out.println(Value);
		
        //Dynamic way
		for (int i = 1; i <=rows; i++) {
			XSSFRow row = sheet.getRow(i);
			for (int j = 0; j < lastcellnum; j++) {
				XSSFCell column = row.getCell(j);
				DataFormatter format = new DataFormatter(); //-->Used to convert other datatypes to string anyways we need to pass string type to sendkeys method.
				String formattedvalue =format.formatCellValue(column);
//				String Value = column.getStringCellValue(); -->Throws error if the data contains other type of datatypes
				System.out.println(formattedvalue);

			}
		}
		wbook.close();
		fis.close();

	}

}
