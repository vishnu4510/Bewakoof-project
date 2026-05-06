package com.bewakoof.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bewakoof.base.Baseclass;
import com.bewakoof.pages.Homepage;

public class Hometest extends Baseclass {
	
	 Homepage hp;
	 
	 @Test
	 public void verifyhomepage() throws InterruptedException {
		 test=extent.createTest("home page verifiaction");
		 hp=new Homepage(driver);
		 boolean logos=hp.VerifyLogodisplayed();
		 Assert.assertTrue(logos,"Logo is not displayed");
		 
		 boolean sreach=hp.Verifysearchdisplayed();
		 Assert.assertTrue(sreach , "Sreach bar is not displayed");
		 
		 boolean cart=hp.VerifyCartbardisplayed();
		 Assert.assertTrue(cart, "Cart bar is not displayed");
		 
		 boolean men=hp.Verifymenbuttondisplayed();
		 Assert.assertTrue(men ,"Men button is not displayed");
		 
		 boolean women =hp.Verifywomenbuttondisplayed();
		 Assert.assertTrue(women,"women button is not displayed");
		 
		 boolean headings =hp.Headingdisplayed();
		 Assert.assertTrue(headings,"heading not displayed");
		 
		 hp.Verifysearchproduct("tshirt");
		 


}
	 
}
