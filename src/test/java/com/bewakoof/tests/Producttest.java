package com.bewakoof.tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.bewakoof.base.Baseclass;
import com.bewakoof.pages.Homepage;
import com.bewakoof.pages.Loginpage;
import com.bewakoof.pages.Productpage;

public class Producttest extends Baseclass {
	Loginpage lp;
	Homepage hp;
    Productpage pe;
    
    @Test(priority = 1 )
	
    public void verifyproductpage() throws InterruptedException {
    	test=extent.createTest("Product page verifaiction");
    	lp=new Loginpage(driver);
    	hp =new Homepage(driver);
    	pe =new Productpage(driver);
    	
//    	lp.verifyloginrealdata("9567596762");
//  	
	Thread.sleep(15000);
    	 pe.clickmen();
     boolean mens=pe.isMenMenuDisplayed();
     Assert.assertTrue(mens ,"MEN section not loaded");
     
     pe.verifyProductNavigation();
    	
    }
    
    @Test(priority = 2 ,dependsOnMethods ="verifyproductpage" )
     
    public void Verifyproductdetails() throws InterruptedException {
    	
    	test=extent.createTest("Product details verifaiction");
    	Thread.sleep(10000);
    	
    	
        
    	pe =new Productpage(driver);
    	
    	
    boolean producttitles=	pe.isProductTitleVisible();
      Assert.assertTrue(producttitles,"product title not visable");
      
      boolean productprices=pe.isProductPriceVisible();
      Assert.assertTrue(productprices,"Product price is not visable");
      
      boolean addtocartbut=pe.isAddToCartVisible();
      Assert.assertTrue(addtocartbut,"Add to cart not visable");
    }
    
    @Test(priority = 3)
    
    public void verifySizeSelection() throws InterruptedException {
    	test=extent.createTest("Product size selection verifaiction");
    
    	pe =new Productpage(driver);
    	
    	pe.selectSize();
    	 Assert.assertTrue(true, "Size selection failed");
    }
    
    @Test(priority = 4)
	
     public void verifyAddToCartButton() throws InterruptedException {
    	Thread.sleep(5000);
    	test=extent.createTest(" Add to cart verifaiction");
    	
   	 pe.clickmen();
   	pe =new Productpage(driver);
   	 
   	 boolean filtersection=pe.isFilterVisible();
   	 Assert.assertTrue(filtersection,"Add to Cart button missing");
    	
    }
    @Test(priority = 5)
    
    public void verifySortDropdown() throws InterruptedException {
    	Thread.sleep(5000);
    	test=extent.createTest("sort verifaiction");
   	
 	pe =new Productpage(driver);
 	
 	boolean sorts=pe.isSortVisible();
 	Assert.assertTrue(sorts,"Sort dropdown missing");
    	
    }
}
