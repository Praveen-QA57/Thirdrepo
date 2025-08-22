package utils;

import org.testng.annotations.DataProvider;

public class datas {

	
	@DataProvider(name="testdata")
	public String[][] getdata() {
		
		String[][] exceldata = Readexcelintegration.getexceldata();
//		String [][] data =new String[3][2];
		
		return exceldata;
		
	}
	
	
	
	
	
	
}
