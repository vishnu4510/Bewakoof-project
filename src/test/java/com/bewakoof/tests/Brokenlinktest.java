package com.bewakoof.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.apache.commons.compress.harmony.unpack200.bytecode.NewAttribute;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.bewakoof.base.Baseclass;
import com.bewakoof.pages.Loginpage;
import com.bewakoof.pages.Productpage;

public class Brokenlinktest extends Baseclass {
	Loginpage lp;
	Productpage pe;
	
	@Test
	public void verifymultipleelements() throws InterruptedException {
		test=extent.createTest(" broken link verifaiction");
		pe =new Productpage(driver);
		Thread.sleep(5000);
		pe.clickmen();
		Thread.sleep(5000);
		List<WebElement>links= driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		for(int i=0;i<links.size();i++) {
			String hrefval=links.get(i).getDomAttribute("href");
			System.out.println(hrefval);
		}
		
	}
	private void verifylink(String hrefval) {
		// TODO Auto-generated method stub
		 try {
		URI uri=new URI(hrefval);
		 HttpURLConnection con= (HttpURLConnection) uri.toURL().openConnection();
		 if(con.getResponseCode()==404) {
			 System.out.println("invaid Link "+hrefval);
		 }else {
			 System.out.println("success Link "+hrefval);
		 }}
		 catch(Exception e) {
			 System.out.println(e.getMessage());
		 
		 
			 
		 }
		 
		 
		 
		 
		
		
	}


}
	

