package Testscripts;

import org.testng.annotations.Test;

import utils.datas;

public class test1 {

	
	@Test(dataProvider = "testdata",dataProviderClass = datas.class)
	public void login(String datas[]) {
		
		System.out.println("Email " +datas[0]);
		System.out.println("pass " +datas[1]);
		
	}
	
	
}
