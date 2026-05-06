 package com.bewakoof.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bewakoof.base.Baseclass;
import com.bewakoof.pages.Cartpage;
import com.bewakoof.pages.Checkoutpage;
import com.bewakoof.pages.Homepage;
import com.bewakoof.pages.Loginpage;
import com.bewakoof.pages.Productpage;

public class Checkouttest extends Baseclass {
	Loginpage lp;
	Homepage hp;
    Productpage pe;
    Cartpage cp;
    Checkoutpage chp;
	

    @Test(priority = 1)
    public void  verifyCheckoutFlow() throws InterruptedException {
    	 test=extent.createTest("checkout verifaiction");
     	lp=new Loginpage(driver);
     	hp =new Homepage(driver);
     	pe =new Productpage(driver);
     	cp=new Cartpage(driver);
     	chp=new Checkoutpage(driver);
     	
//   	lp.verifyloginrealdata("9567596762");    	
//	Thread.sleep(16000);
//    	 pe.clickmen();
//    	 Thread.sleep(3000);
//    	 pe.verifyProductNavigation();
//    	 pe.selectSize();
//    	 
//  	 cp.clickAddToCart();
    	 
    	chp.clickCheckout();
    	chp.clickProceed();
    	chp.selectAddress();
    	
    	Assert.assertTrue(chp.areAllPaymentOptionsVisible(),"Some payment options are missing");

	
      chp.Enterthecarddetails( "02/27", "1234", "vsiibdudhwhwid");
    	
    }

}
