package com.bewakoof.tests;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;


import com.bewakoof.base.Baseclass;
import com.bewakoof.pages.Homepage;
import com.bewakoof.pages.Loginpage;
import com.bewakoof.util.Excelutil;

public class Logintest extends Baseclass {
	Loginpage lp;
	
	
	@Test(priority = 1 )
	public void VerifyLogin() throws InterruptedException {
		test=extent.createTest("Login Verification");
		
		lp=new Loginpage(driver);
		
		 
		 String x1="C:\\AUTOMATION\\SELENIUM\\ECLIPSE\\Bewakoofprojectmain\\src\\test\\resources\\TestData\\Beproject.xlsx";
		 String Sheet="Sheet1";
		 int rowCount = Excelutil.getRowCount(x1, Sheet);
		 System.out.println(rowCount);
		 
		 for(int i=1;i<=rowCount;i++) {
			 String mobile_number= Excelutil.getcellvalue(x1, Sheet, i, 0);
			 
				lp.VerifyLogin(mobile_number);	 
				
				if(mobile_number.length()== 10) {
  boolean buttons=lp.VerifyContinueButtonEnabled();
    Assert.assertTrue(buttons,"contionus is not enabled");

	lp.ClickContinue();
	
	 
	
	 //driver.navigate().back();
				}else {
					  boolean buttons=lp.VerifyContinueButtonEnabled();
					Assert.assertFalse(buttons,"Button should be diabled");
					Thread.sleep(2000);					 driver.navigate().back();
				}
				
				
	}
		 
		// lp.verifylogout();
		 	
}
	@Test(priority = 2)
	
	public void verifyloginreal() throws InterruptedException {
		test=extent.createTest("Account Verification");
		Thread.sleep(2000);	
		lp=new Loginpage(driver);
		 
//		lp.verifyloginrealdata("9567596762");
//		Thread.sleep(2000);	
		lp.openMyAccount();
		lp.verifyorder();
	
		Thread.sleep(2000);
		lp.VerifyMyaccount();
		Thread.sleep(2000);
		lp.verifyAddressAndAddNew();
		Thread.sleep(2000);
		
		
		
	}
	
		
		
	
	
	
}
