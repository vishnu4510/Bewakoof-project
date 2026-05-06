package com.bewakoof.tests;

import org.testng.annotations.Test;

import com.bewakoof.base.Baseclass;
import com.bewakoof.pages.Cartpage;
import com.bewakoof.pages.Homepage;
import com.bewakoof.pages.Loginpage;
import com.bewakoof.pages.Productpage;

public class Carttest extends Baseclass {
	Loginpage lp;
	Homepage hp;
    Productpage pe;
    Cartpage cp;
    
    @Test(priority = 1 )
  
	public void addProductToCartTest() throws InterruptedException {
    	  test=extent.createTest("cart page verifaiction");
    	lp=new Loginpage(driver);
    	hp =new Homepage(driver);
    	pe =new Productpage(driver);
    	cp=new Cartpage(driver);
    	
//    	lp.verifyloginrealdata("9567596762");    	
      	Thread.sleep(6000);
        	 pe.clickmen();
        	
        	cp.clickshirt();
        	 pe.verifyProductNavigation();
        	 pe.selectSize();
        	 
        	 cp.clickAddToCart();
		
	}
	

}
